package cm.savoirplus.commun.securite;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Duration;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtTimestampValidator;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

/** La cle secrete qui signe les jetons (HS256), et les outils de Spring pour les creer et les controler. */
@Configuration
public class TokenConfig {

    private static final Logger LOG = LoggerFactory.getLogger(TokenConfig.class);
    private static final int MIN_LENGTH = 32; // octets, impose par HS256

    @Bean
    SecretKey tokenKey(@Value("${savoirplus.token.secret}") String secret) {
        byte[] key = secret.getBytes(StandardCharsets.UTF_8);
        if (secret.isBlank()) {
            LOG.warn("JWT_SECRET est absent : cle aleatoire, les sessions seront perdues au redemarrage.");
            key = new byte[MIN_LENGTH];
            new SecureRandom().nextBytes(key);
        } else if (key.length < MIN_LENGTH) {
            throw new IllegalStateException("JWT_SECRET doit contenir au moins " + MIN_LENGTH + " caracteres.");
        }
        return new SecretKeySpec(key, "HmacSHA256");
    }

    @Bean
    JwtEncoder jwtEncoder(SecretKey tokenKey) {
        return NimbusJwtEncoder.withSecretKey(tokenKey).algorithm(MacAlgorithm.HS256).build();
    }

    @Bean
    JwtDecoder jwtDecoder(SecretKey tokenKey) {
        NimbusJwtDecoder decoder = NimbusJwtDecoder.withSecretKey(tokenKey).macAlgorithm(MacAlgorithm.HS256).build();
        // Par defaut, Spring accepte un jeton 60 secondes apres son expiration
        decoder.setJwtValidator(new JwtTimestampValidator(Duration.ZERO));
        return decoder;
    }
}
