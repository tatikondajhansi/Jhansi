package com.healthcare.patient.dto;

import com.healthcare.patient.domain.MedicalRecord;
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
public class MedicalRecordResponse {

    private UUID id;
    private UUID patientId;
    private MedicalRecord.RecordType recordType;
    private String title;
    private String description;
    private LocalDate recordedDate;
    private String recordedBy;
    private Instant createdAt;
}
