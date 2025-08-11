package com.project.admin.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * {@code JwtAuthenticationFilter} is a custom security filter that executes once per request
 * to validate and process JWT-based authentication for incoming HTTP requests.
 * <p>
 * This filter extracts the JWT token from the {@code Authorization} header,
 * validates it using {@link JwtUtil}, and sets the authenticated user in
 * the {@link SecurityContextHolder} if the token is valid.
 * </p>
 *
 * <h2>Workflow:</h2>
 * <ol>
 *     <li>Retrieve the {@code Authorization} header from the incoming request.</li>
 *     <li>Check if the header contains a Bearer token.</li>
 *     <li>Extract the JWT token and retrieve the username.</li>
 *     <li>Validate the token using {@link JwtUtil}.</li>
 *     <li>Set authentication in the security context if the token is valid.</li>
 *     <li>Pass the request along the filter chain.</li>
 * </ol>
 *
 * <p><strong>Note:</strong> If the token is missing or invalid, the filter simply forwards
 * the request without setting authentication.</p>
 *
 * @author
 * @since 1.0
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    /**
     * Utility for JWT operations such as extracting username
     * and validating token signatures.
     */
    private final JwtUtil jwtUtil;

    /**
     * Processes each request to check for JWT authentication.
     *
     * @param request     the incoming HTTP request
     * @param response    the HTTP response
     * @param filterChain the filter chain to pass control to the next filter
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        if (username != null && jwtUtil.isTokenValid(token)) {
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());

            authToken.setDetails(
                    new WebAuthenticationDetailsSource().buildDetails(request)
            );

            SecurityContextHolder.getContext().setAuthentication(authToken);
        }

        filterChain.doFilter(request, response);
    }
}
