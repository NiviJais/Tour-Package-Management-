package com.mapmytour.TourPackageService.security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ApiKeyAuthFilter extends OncePerRequestFilter {

    private final String headerName;
    private final String apiKey;

    public ApiKeyAuthFilter(String headerName, String apiKey) {
        this.headerName = headerName;
        log.info("headerName: {}",headerName);
        this.apiKey = apiKey;
        log.info("ApiKey: {}",apiKey);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String requestKey = request.getHeader(headerName);
        log.info("requestKey: {}",requestKey);
        if (requestKey == null || !requestKey.equals(apiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized - Invalid API Key");
            return;
        }
        
     //  Mark request as authenticated
        Authentication auth = new UsernamePasswordAuthenticationToken(
                "apiKeyUser", null, Collections.emptyList()
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        
        filterChain.doFilter(request, response);
    }
}
