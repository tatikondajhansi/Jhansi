package com.healthcare.patient.dto;

import com.healthcare.patient.domain.MedicalRecord;
import com.healthcare.patient.domain.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    PatientResponse toResponse(Patient patient);

    Patient toEntity(CreatePatientRequest request);

    @Mapping(target = "patientId", source = "patient.id")
    MedicalRecordResponse toRecordResponse(MedicalRecord record);
}
