package com.healthcare.review.domain;

import com.healthcare.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.UUID;

@Entity @Table(name = "reviews", uniqueConstraints = @UniqueConstraint(columnNames = {"appointment_id"}))
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Review extends BaseEntity {
    @Column(name = "doctor_id", nullable = false) private UUID doctorId;
    @Column(name = "patient_id", nullable = false) private UUID patientId;
    @Column(name = "appointment_id", nullable = false) private UUID appointmentId;
    @Min(1) @Max(5) private int rating;
    @Column(length = 1000) private String comment;
}
