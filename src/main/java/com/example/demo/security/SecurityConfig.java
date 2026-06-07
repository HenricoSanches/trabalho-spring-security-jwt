package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(auth -> auth

    .requestMatchers("/auth/**")
    .permitAll()

    .requestMatchers("/h2-console/**")
    .permitAll()

    .requestMatchers("/usuarios/**")
    .hasRole("ADMIN")

    .requestMatchers("/categorias/**")
    .hasRole("ADMIN")

    .requestMatchers("/chamados/**")
    .hasAnyRole(
            "ADMIN",
            "TECNICO",
            "CLIENTE"
    )

    .requestMatchers("/respostas/**")
    .hasAnyRole(
            "ADMIN",
            "TECNICO"
    )

    .anyRequest()
    .authenticated()
);

        http.headers(headers ->
                headers.frameOptions(frame -> frame.disable()));

        http.addFilterBefore(
                jwtFilter,
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }
}

