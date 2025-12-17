package com.hotel.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring().requestMatchers(
                "/CSS/**",
                "/js/**",
                "/Images/**",
                "/webjars/**"
        );
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        "/OceanBlue/Login",
                        "/OceanBlue/Signup",
                        "/Users/Login",
                        "/Users/Signup",
                        "/css/**",
                        "/js/**"
                ).permitAll()
                
                .anyRequest().authenticated()
            )
            .formLogin(login -> login
                .loginPage("/OceanBlue/Login")
                .loginProcessingUrl("/Users/Login")
                .usernameParameter("userEmail")     
                .passwordParameter("userPassword") 
                .defaultSuccessUrl("/OceanBlue", true)
                .failureUrl("/OceanBlue/Login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/OceanBlue/Login")
                .permitAll()
            );

        return http.build();
    }
}
