package com.example.bank.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth

                        // Public endpoint
                        .requestMatchers(HttpMethod.GET, "/banks")
                        .permitAll()

                        // ADMIN and CUSTOMER can view a bank
                        .requestMatchers(HttpMethod.GET, "/banks/{id}")
                        .hasAnyRole("ADMIN", "CUSTOMER")

                        // ADMIN only: Create
                        .requestMatchers(HttpMethod.POST, "/banks")
                        .hasRole("ADMIN")

                        // ADMIN only: Update
                        .requestMatchers(HttpMethod.PUT, "/banks/{id}")
                        .hasRole("ADMIN")

                        // ADMIN only: Delete
                        .requestMatchers(HttpMethod.DELETE, "/banks/{id}")
                        .hasRole("ADMIN")

                        // Protect account endpoints
                        .requestMatchers("/banks/{bankId}/accounts/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/csrf")
                        .authenticated()

                        .requestMatchers(HttpMethod.POST, "/token")
                        .authenticated()

                        .anyRequest().denyAll()
                )
                .httpBasic(Customizer.withDefaults());


        http.oauth2ResourceServer(oauth -> oauth
                .jwt(jwt -> jwt
                        .jwtAuthenticationConverter(jwtAuthenticationConverter())
                )
        );

        return http.build();

    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter roles =
                new JwtGrantedAuthoritiesConverter();

        roles.setAuthoritiesClaimName("roles");
        roles.setAuthorityPrefix("");

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(roles);

        return converter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean

    public UserDetailsService userDetailsService(
           PasswordEncoder encoder,
           @Value("${BANK_ADMIN_PASSWORD}") String  adminPassword,
           @Value("${BANK_CUSTOMER_PASSWORD}") String customerPassword) {

        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode(adminPassword))
                .roles("ADMIN")
                .build();

        UserDetails customer = User.withUsername("customer")
                .password(encoder.encode(customerPassword))
                .roles("CUSTOMER")
                .build();
        return new InMemoryUserDetailsManager(admin, customer);
    }
}

