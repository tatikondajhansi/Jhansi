package com.healthcare.doctor.dto;

import com.healthcare.doctor.domain.Doctor;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class DoctorDto {
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class CreateRequest {
        @NotNull private UUID userId;
        @NotBlank private String specialization;
        @NotBlank private String licenseNumber;
        @NotNull @DecimalMin("0") private BigDecimal consultationFee;
        private String bio; private String city; private String state;
        private Double latitude; private Double longitude;
    }
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class UpdateRequest {
        private String specialization; private BigDecimal consultationFee;
        private String bio; private String city; private String state;
        private Double latitude; private Double longitude;
    }
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class Response {
        private UUID id; private UUID userId; private String specialization;
        private String licenseNumber; private BigDecimal consultationFee;
        private Double rating; private String bio; private String city; private String state;
        private Double latitude; private Double longitude; private boolean active;
        private Instant createdAt;
    }
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class AvailabilityRequest {
        @NotNull private java.time.DayOfWeek dayOfWeek;
        @NotNull private java.time.LocalTime startTime;
        @NotNull private java.time.LocalTime endTime;
    }
}
