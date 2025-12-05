package com.sathya.spring.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.sathya.spring.jwt.jwtutils.JwtFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // CSRF not needed for JWT-based stateless API
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/login").permitAll()  //  Login is public
                .requestMatchers("/greeting").authenticated() 
                .anyRequest().authenticated()                  //  All others need token
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); //  Register filter

        return http.build();
    }

    //   To enable AuthenticationManager (optional for future login logic)
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//        return config.getAuthenticationManager();
//    }
}
