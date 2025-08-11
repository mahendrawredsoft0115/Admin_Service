package com.project.admin.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Security configuration for the Admin Service.
 * <p>
 * This class defines the Spring Security setup, including authentication, authorization rules,
 * JWT filter integration, and session management. Swagger endpoints are exposed for API documentation access.
 * </p>
 */
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    /**
     * Custom JWT authentication filter used to validate JWT tokens for incoming requests.
     */
    private final JwtAuthenticationFilter jwtFilter;

    /**
     * Configures the {@link SecurityFilterChain} for the application.
     * <p>
     * - Disables CSRF for stateless REST APIs. <br>
     * - Allows unrestricted access to Swagger UI and API documentation endpoints. <br>
     * - Allows unrestricted access to the admin dashboard APIs (currently open for testing). <br>
     * - Secures all other endpoints with JWT-based authentication. <br>
     * - Configures stateless session management. <br>
     * - Registers the {@link JwtAuthenticationFilter} before the {@link UsernamePasswordAuthenticationFilter}.
     * </p>
     *
     * @param http the {@link HttpSecurity} configuration
     * @return the configured {@link SecurityFilterChain}
     * @throws Exception if an error occurs while configuring security
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        // Dashboard APIs open for testing
                        .requestMatchers("/api/admin/dashboard/**").permitAll()
                        // All other APIs require authentication
                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /**
     * Provides the {@link AuthenticationManager} bean for authentication purposes.
     *
     * @param config the {@link AuthenticationConfiguration} used to retrieve the authentication manager
     * @return the configured {@link AuthenticationManager}
     * @throws Exception if an error occurs while retrieving the authentication manager
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
