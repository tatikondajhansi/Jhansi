package com.healthcare.patient.dto;

import com.healthcare.patient.domain.Patient;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePatientRequest {

    private LocalDate dateOfBirth;

    private Patient.BloodGroup bloodGroup;

    @Size(max = 500)
    private String address;

    @Size(max = 100)
    private String emergencyContact;

    @Size(max = 20)
    private String emergencyPhone;

    @Size(max = 100)
    private String city;

    @Size(max = 50)
    private String state;

    @Size(max = 20)
    private String postalCode;
}
