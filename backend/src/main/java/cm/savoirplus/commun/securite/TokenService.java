package cm.savoirplus.commun.securite;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

/** Cree le jeton JWT d'une session. Il est signe mais pas chiffre : ne jamais y mettre de secret. */
@Service
public class TokenService {

    static final String ROLE = "role";

    private final JwtEncoder jwtEncoder;
    private final Duration duration;

    public TokenService(JwtEncoder jwtEncoder, @Value("${savoirplus.token.duration}") Duration duration) {
        this.jwtEncoder = jwtEncoder;
        this.duration = duration;
    }

    public record Token(String value, Instant expiresAt) {
    }

    public Token create(String email, String role) {
        Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS); // un JWT compte en secondes
        Instant expiresAt = now.plus(duration);
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(email) // devient Principal.getName()
                .claim(ROLE, role)
                .issuedAt(now)
                .expiresAt(expiresAt)
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String value = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new Token(value, expiresAt);
    }
}
