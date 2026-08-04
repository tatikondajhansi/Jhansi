package com.healthcare.patient.security;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class GatewayAuthenticationFilterTest {

    @Test
    void headerConstantsShouldMatchGateway() {
        assertThat(GatewayAuthenticationFilter.USER_ID_HEADER).isEqualTo("X-User-Id");
        assertThat(GatewayAuthenticationFilter.USER_ROLE_HEADER).isEqualTo("X-User-Role");
    }

    @Test
    void userIdShouldParseAsUuid() {
        UUID id = UUID.fromString("a0000000-0000-4000-8000-000000000003");
        assertThat(id).isNotNull();
    }
}
