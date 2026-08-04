package com.healthcare.doctor.domain;

import com.healthcare.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "doctors")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Doctor extends BaseEntity {
    @Column(name = "user_id", nullable = false, unique = true) private UUID userId;
    @Column(nullable = false) private String specialization;
    @Column(name = "license_number", nullable = false, unique = true) private String licenseNumber;
    @Column(name = "consultation_fee", nullable = false) private BigDecimal consultationFee;
    @Builder.Default private Double rating = 0.0;
    @Column(columnDefinition = "TEXT") private String bio;
    private String city;
    private String state;
    @Column(name = "latitude") private Double latitude;
    @Column(name = "longitude") private Double longitude;
    @Builder.Default private boolean active = true;
}
