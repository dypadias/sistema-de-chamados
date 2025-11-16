package com.portfolio.simulado.sistemadechamados.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Classe de Configuração
@EnableWebSecurity // Liga a segurança web
public class SecurityConfig {

    @Bean // Diz ao Spring: "Guarde este objeto para quem pedir (ex: UsuarioService)"
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Usando o algoritmo Bcrypt
    }

    // Por enquanto, vamos desabilitar a segurança em todas as rotas
    // para podermos testar a API facilmente
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desabilita proteção CSRF (necessário para Postman)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // Permite todas as requisições
            );
        return http.build();
    }
}