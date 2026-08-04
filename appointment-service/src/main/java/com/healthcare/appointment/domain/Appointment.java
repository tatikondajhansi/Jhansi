package com.healthcare.appointment.domain;

import com.healthcare.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity @Table(name = "appointments")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Appointment extends BaseEntity {
    @Column(name = "patient_id", nullable = false) private UUID patientId;
    @Column(name = "doctor_id", nullable = false) private UUID doctorId;
    @Column(name = "appointment_datetime", nullable = false) private LocalDateTime appointmentDateTime;
    @Enumerated(EnumType.STRING) @Builder.Default private Status status = Status.SCHEDULED;
    private String reason;
    private String notes;
    @Column(name = "cancellation_reason") private String cancellationReason;
    public enum Status { SCHEDULED, CONFIRMED, COMPLETED, CANCELLED }
}
