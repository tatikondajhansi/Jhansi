package com.healthcare.auth.config;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "jwt")
@Getter
@lombok.Setter
public class JwtProperties {

    private String secret = "your-256-bit-secret-key-change-in-production-must-be-at-least-256-bits-long";
    private long accessTokenExpirationMs = 900_000;
    private long refreshTokenExpirationMs = 604_800_000;
}
