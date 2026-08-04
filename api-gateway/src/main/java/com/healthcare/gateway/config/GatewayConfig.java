package com.healthcare.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Gateway route and filter configuration.
 * Routes are primarily defined in config-server (api-gateway.yml).
 */
@Configuration
public class GatewayConfig {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Bean
    public JwtProperties jwtProperties() {
        return new JwtProperties(jwtSecret);
    }

    public record JwtProperties(String secret) {}
}
