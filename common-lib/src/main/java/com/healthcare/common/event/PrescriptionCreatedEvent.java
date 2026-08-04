package com.healthcare.common.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

/**
 * Published when a new prescription is created for a patient.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PrescriptionCreatedEvent extends BaseEvent {

    private UUID prescriptionId;
    private UUID patientId;
    private UUID doctorId;
    private UUID appointmentId;
    private String fileUrl;
}
