package com.woahnix_backend.config;

import com.woahnix_backend.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain
    ) throws ServletException, IOException {

        Cookie[] cookies = request.getCookies();
        String value = null;

        if(cookies != null){
            for(Cookie c: cookies){
                if("token".equals(c.getName())){
                    value = c.getValue();
                    break;
                }
            }
        }

        if(value != null && jwtService.isTokenValid(value)){
            String principal = jwtService.extractUserId(value);

            UsernamePasswordAuthenticationToken auth = new
                    UsernamePasswordAuthenticationToken(
                            principal, null, Collections.emptyList()
            );

            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        filterChain.doFilter(request , response);
    }
}
