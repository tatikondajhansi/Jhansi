package com.healthcare.patient.dto;

import com.healthcare.patient.domain.Patient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponse {

    private UUID id;
    private UUID userId;
    private LocalDate dateOfBirth;
    private Patient.BloodGroup bloodGroup;
    private String address;
    private String emergencyContact;
    private String emergencyPhone;
    private String city;
    private String state;
    private String postalCode;
    private Instant createdAt;
    private Instant updatedAt;
}
