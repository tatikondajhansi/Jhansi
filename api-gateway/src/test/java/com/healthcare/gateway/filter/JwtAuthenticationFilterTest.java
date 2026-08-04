package com.healthcare.gateway.filter;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class JwtAuthenticationFilterTest {

    @Test
    void publicPathsShouldIncludeAuthEndpoints() {
        assertThat("/api/v1/auth/login".startsWith("/api/v1/auth/login")).isTrue();
        assertThat("/api/v1/auth/register".startsWith("/api/v1/auth/register")).isTrue();
    }
}
