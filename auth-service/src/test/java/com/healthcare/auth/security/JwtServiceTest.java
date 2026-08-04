package com.healthcare.auth.security;

import com.healthcare.auth.config.JwtProperties;
import com.healthcare.auth.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        JwtProperties properties = mock(JwtProperties.class);
        when(properties.getSecret()).thenReturn("your-256-bit-secret-key-change-in-production-must-be-at-least-256-bits-long");
        when(properties.getAccessTokenExpirationMs()).thenReturn(900_000L);
        jwtService = new JwtService(properties);
    }

    @Test
    void shouldGenerateAndValidateToken() {
        UUID userId = UUID.randomUUID();
        User user = User.builder()
                .email("test@healthcare.com")
                .role(User.Role.PATIENT)
                .build();
        user.setId(userId);

        String token = jwtService.generateAccessToken(user);

        assertThat(token).isNotBlank();
        assertThat(jwtService.isTokenValid(token)).isTrue();
        assertThat(jwtService.extractUserId(token)).isEqualTo(user.getId());
    }
}
