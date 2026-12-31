package cm.savoirplus.utilisateur.service.impl;

import cm.savoirplus.commun.erreur.AccountDisabledException;
import cm.savoirplus.commun.erreur.InvalidCredentialsException;
import cm.savoirplus.commun.erreur.TooManyAttemptsException;
import cm.savoirplus.commun.securite.TokenService;
import cm.savoirplus.utilisateur.dto.LoggedInUserResponse;
import cm.savoirplus.utilisateur.dto.LoginRequest;
import cm.savoirplus.utilisateur.dto.LoginResponse;
import cm.savoirplus.utilisateur.entity.LoginAttempt;
import cm.savoirplus.utilisateur.repository.LoginAccount;
import cm.savoirplus.utilisateur.repository.LoginAttemptRepository;
import cm.savoirplus.utilisateur.service.LoginService;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoginServiceImpl implements LoginService {

    static final int MAX_FAILURES = 5;
    static final Duration BLOCK_DURATION = Duration.ofMinutes(15);

    private final LoginAttemptRepository attempts;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final String dummyHash;

    public LoginServiceImpl(LoginAttemptRepository attempts, PasswordEncoder passwordEncoder,
                            TokenService tokenService) {
        this.attempts = attempts;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
        this.dummyHash = passwordEncoder.encode(UUID.randomUUID().toString());
    }

    /** noRollbackFor : sans lui, l'exception annulerait la transaction et l'echec ne serait jamais compte. */
    @Override
    @Transactional(noRollbackFor = InvalidCredentialsException.class)
    public LoginResponse login(LoginRequest request) {
        String email = request.email().strip().toLowerCase(Locale.ROOT);
        LocalDateTime now = LocalDateTime.now();
        rejectIfBlocked(email, now);

        Optional<LoginAccount> account = attempts.findAccount(email);
        // Compte inconnu : on compare quand meme, pour que le temps de reponse ne revele pas son absence.
        String passwordHash = account.map(LoginAccount::getPasswordHash).orElse(dummyHash);
        boolean passwordMatches = passwordEncoder.matches(request.password(), passwordHash);

        if (account.isEmpty() || !passwordMatches) {
            attempts.addFailure(email, now, now.minus(BLOCK_DURATION), MAX_FAILURES, now.plus(BLOCK_DURATION));
            throw new InvalidCredentialsException();
        }
        if (!account.get().getActive()) {
            throw new AccountDisabledException();
        }
        attempts.clearFailures(email);
        return buildResponse(account.get());
    }

    private void rejectIfBlocked(String email, LocalDateTime now) {
        Optional<LoginAttempt> attempt = attempts.findById(email);
        if (attempt.isPresent() && attempt.get().isBlockedAt(now)) {
            Duration remaining = Duration.between(now, attempt.get().getBlockedUntil());
            // Arrondi a la minute superieure, pour ne jamais annoncer 0 minute
            throw new TooManyAttemptsException(remaining.plusSeconds(59).toMinutes());
        }
    }

    private LoginResponse buildResponse(LoginAccount account) {
        TokenService.Token token = tokenService.create(account.getEmail(), account.getRole());
        return new LoginResponse(token.value(), token.expiresAt(), LoggedInUserResponse.from(account));
    }
}
