package com.bibliotheque.api.config;


import com.bibliotheque.api.service.JwtService;
import com.bibliotheque.api.service.MyUserDetailsService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {



    private final JwtService jwtService;

    private final MyUserDetailsService userDetailsService;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        System.out.println("JWT FILTER EXECUTED");

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String token = authHeader.substring(7);
            System.out.println("token: " + token);
            String username = jwtService.extractUsername(token);
            System.out.println("username: " + username);

            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            System.out.println("userDetails: " + userDetails);


            System.out.println("Authentication actuelle : " + SecurityContextHolder.getContext().getAuthentication());

            if (!jwtService.validateToken(token, userDetails)) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }



            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                UsernamePasswordAuthenticationToken authentication =
                        UsernamePasswordAuthenticationToken.authenticated(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                SecurityContext context = SecurityContextHolder.createEmptyContext();

                context.setAuthentication(authentication);
                SecurityContextHolder.setContext(context);

                System.out.println(userDetails.getUsername());
                System.out.println(userDetails.getAuthorities());
            }

        } catch (JwtException | IllegalArgumentException | UsernameNotFoundException e) {
            System.out.println(e.getMessage());
            SecurityContextHolder.clearContext();
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
        System.out.println("yup");
    }
}
