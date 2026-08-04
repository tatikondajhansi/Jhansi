package com.healthcare.common.dto;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {

    @Test
    void successResponseShouldContainData() {
        ApiResponse<String> response = ApiResponse.success("Hello");

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getData()).isEqualTo("Hello");
        assertThat(response.getTimestamp()).isNotNull();
    }

    @Test
    void errorResponseShouldContainMessage() {
        ApiResponse<Void> response = ApiResponse.error("Something went wrong");

        assertThat(response.isSuccess()).isFalse();
        assertThat(response.getMessage()).isEqualTo("Something went wrong");
    }
}
