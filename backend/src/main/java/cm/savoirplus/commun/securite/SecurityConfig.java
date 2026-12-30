package cm.savoirplus.commun.securite;

import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

/**
 * Qui a le droit d'appeler quoi.
 *
 * PROVISOIRE : l'identification se fait en HTTP Basic (e-mail + mot de passe a chaque requete),
 * pour que chacun puisse tester les routes protegees des maintenant. La tache "Me connecter"
 * la remplacera par un jeton JWT. Les regles d'acces ci-dessous ne changeront pas.
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        HttpStatusEntryPoint nonIdentifie = new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED);
        return http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable()) // inutile : pas de session ni de cookie
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(regles -> regles
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/matieres").permitAll()
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/lecons/*/visionnage").hasRole("ELEVE")
                        .anyRequest().authenticated())
                .httpBasic(basic -> basic.authenticationEntryPoint(nonIdentifie))
                .exceptionHandling(e -> e.authenticationEntryPoint(nonIdentifie))
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(DataSource dataSource) {
        JdbcDaoImpl utilisateurs = new JdbcDaoImpl();
        utilisateurs.setDataSource(dataSource);
        utilisateurs.setUsersByUsernameQuery(
                "SELECT email, mot_de_passe_hache, actif FROM utilisateur WHERE lower(email) = lower(?)");
        utilisateurs.setAuthoritiesByUsernameQuery(
                "SELECT email, 'ROLE_' || role FROM utilisateur WHERE lower(email) = lower(?)");
        return utilisateurs;
    }
}
