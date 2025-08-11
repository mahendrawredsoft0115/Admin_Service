package com.project.admin.config;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

/**
 * Utility class for handling JWT (JSON Web Token) operations such as
 * extracting username and validating tokens.
 * <p>
 * This class uses a 256-bit secret key to sign and verify JWT tokens.
 * </p>
 */
@Component
public class JwtUtil {

    /**
     * Secret key used for signing JWT tokens (256-bit).
     * <p>
     * NOTE: This key should be securely stored and never exposed publicly.
     * </p>
     */
    private final String SECRET = "4k3oZ+mUUGSS+c3BZ6knVEvrAa2eo/0Cd6Iu2DUF8Jo=#";

    /**
     * Generates and returns the {@link Key} instance used for JWT signing and validation.
     *
     * @return the secret signing key.
     */
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    /**
     * Extracts the username (subject) from the provided JWT token.
     *
     * @param token the JWT token from which the username needs to be extracted.
     * @return the username (subject) stored in the token.
     * @throws JwtException if the token is invalid or cannot be parsed.
     */
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /**
     * Validates the provided JWT token.
     *
     * @param token the JWT token to be validated.
     * @return {@code true} if the token is valid, {@code false} otherwise.
     */
    public boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSignKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
