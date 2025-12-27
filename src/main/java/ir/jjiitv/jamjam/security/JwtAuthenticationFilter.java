package ir.jjiitv.jamjam.security;

import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String ctype = request.getContentType();
        if (ctype != null && ctype.toLowerCase().startsWith("multipart/")) {
            // Don't read or wrap the body for multipart requests — let Spring handle it.
            filterChain.doFilter(request, response);
            return;
        }


        String authHeader = request.getHeader("Authorization");
        System.out.println("Authorization header: " + authHeader);
        String jwt = null;
        String username = null;
        try {
            // Check if header is present and in the correct format
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                jwt = authHeader.substring(7); // Extract JWT
                System.out.println("Extracted JWT: " + jwt);
                username = jwtTokenUtil.getUsernameFromJwtToken(jwt);  // Extract username
                System.out.println("Extracted Username: " + username);
            } else {
                System.out.println("Authorization header missing or not starting with 'Bearer '");
            }

            // Validate JWT token
            if (jwt != null && !jwtTokenUtil.validateJwtToken(jwt)) {
                System.out.println("JWT validation failed for token: " + jwt);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid or expired JWT token");
                return;
            }

            // If username is extracted and no authentication exists yet, authenticate the user
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userService.loadUserByUsername(username);
                if (user == null) {
                    System.out.println("User not found for username: " + username);
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("User not found");
                    return;
                }
                System.out.println("Loaded user: " + user.getUsername());

                // Revalidate JWT (optional, but ensures that token is still valid)
                if (jwtTokenUtil.validateJwtToken(jwt)) {
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(user, null, null);
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    System.out.println("User " + username + " successfully authenticated.");
                }
            }
        } catch (Exception e) {
//            System.out.println("Exception during JWT authentication: " + e.getMessage());
//            e.printStackTrace();
//            response.setContentType("application/json");
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("{\"message\": \"Error occurred during authentication: " + e.getMessage() + "\"}");
//            return;
        }

        // Continue filter chain
        filterChain.doFilter(request, response);
    }

}
