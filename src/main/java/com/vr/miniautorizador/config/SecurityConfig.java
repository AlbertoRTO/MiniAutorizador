package com.vr.miniautorizador.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuração de segurança da aplicação
 * Define autenticação básica com usuário e senha fixos
 * Usuário: autorizador / Senha: autorizador
 */
@Configuration
public class SecurityConfig {

    /**
     * Configura a cadeia de filtros de segurança
     * - Desabilita CSRF (não necessário para API REST)
     * - Permite acesso livre ao endpoint de saúde
     * - Exige autenticação para todos os outros endpoints
     * - Usa autenticação HTTP Basic
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desabilita proteção CSRF
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/health").permitAll() // Permite acesso ao health check
                .requestMatchers("/", "/status").permitAll() // Permite acesso à página inicial e status
                .requestMatchers("/swagger-ui/**", "/api-docs/**", "/swagger-ui.html").permitAll() // Permite acesso ao Swagger
                .anyRequest().authenticated() // Exige autenticação para tudo mais
            )
            .httpBasic(Customizer.withDefaults()); // Usa autenticação básica
        return http.build();
    }

    /**
     * Cria um usuário em memória para autenticação
     * Usuário: autorizador
     * Senha: autorizador
     */
    @Bean
    public UserDetailsService users(PasswordEncoder encoder) {
        UserDetails user = User.withUsername("username")
            .password(encoder.encode("password"))
            .roles("USER")
            .build();
        return new InMemoryUserDetailsManager(user);
    }

    /**
     * Define o codificador de senhas
     * Usa BCrypt para criptografar as senhas
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


