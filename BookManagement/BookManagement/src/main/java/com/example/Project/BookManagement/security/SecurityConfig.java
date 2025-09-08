package com.example.Project.BookManagement.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
          
            .csrf(csrf -> csrf.disable()) // disable CSRF for APIs
            .authorizeHttpRequests(auth -> auth
            		.requestMatchers("/api/users/**").permitAll() // allow user creation
                .requestMatchers("/api/books").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/api/books/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/api/books").hasRole("ADMIN")
                .requestMatchers("/api/books/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .httpBasic();
        // use basic auth for testing in Postman

        return http.build();
    }
    

}

