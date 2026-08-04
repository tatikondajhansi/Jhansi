package com.healthcare.common.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

/**
 * Published when an appointment is cancelled by patient, doctor, or admin.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AppointmentCancelledEvent extends BaseEvent {

    private UUID appointmentId;
    private UUID patientId;
    private UUID doctorId;
    private String cancellationReason;
}
