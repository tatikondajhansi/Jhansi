package com.healthcare.patient.dto;

import com.healthcare.patient.domain.MedicalRecord;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateMedicalRecordRequest {

    @NotNull
    private MedicalRecord.RecordType recordType;

    @NotBlank @Size(max = 200)
    private String title;

    private String description;

    private LocalDate recordedDate;

    @Size(max = 100)
    private String recordedBy;
}
