package com.mapmytour.TourPackageService.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.mapmytour.TourPackageService.security.ApiKeyAuthFilter;

@Configuration
public class SecurityConfig {

    @Value("${header.name}")
    private String headerName;

    @Value("${api.security.key}")
    private String apiKey;

    
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                   .authorizeHttpRequests(auth -> auth.requestMatchers("/api/**").authenticated()
                               .anyRequest().permitAll())
                   .addFilterBefore(new ApiKeyAuthFilter(headerName, apiKey), 
                           UsernamePasswordAuthenticationFilter.class)
                   .build();
    }

}
