package com.healthcare.patient.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.patient.dto.CreateMedicalRecordRequest;
import com.healthcare.patient.dto.CreatePatientRequest;
import com.healthcare.patient.dto.MedicalRecordResponse;
import com.healthcare.patient.dto.PatientResponse;
import com.healthcare.patient.dto.UpdatePatientRequest;
import com.healthcare.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Tag(name = "Patients", description = "Patient profile and medical history APIs")
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create patient profile (ADMIN only)")
    public ApiResponse<PatientResponse> create(@Valid @RequestBody CreatePatientRequest request) {
        return ApiResponse.success("Patient profile created", patientService.createPatient(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get patient by ID")
    public ApiResponse<PatientResponse> getById(@PathVariable UUID id) {
        return ApiResponse.success(patientService.getPatientById(id));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get patient profile by auth user ID")
    public ApiResponse<PatientResponse> getByUserId(@PathVariable UUID userId) {
        return ApiResponse.success(patientService.getPatientByUserId(userId));
    }

    @GetMapping
    @Operation(summary = "List all patients (ADMIN/DOCTOR only)")
    public ApiResponse<Page<PatientResponse>> list(
            @PageableDefault(size = 20) Pageable pageable) {
        return ApiResponse.success(patientService.listPatients(pageable));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update patient profile")
    public ApiResponse<PatientResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePatientRequest request) {
        return ApiResponse.success(patientService.updatePatient(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete patient profile (ADMIN only)")
    public void delete(@PathVariable UUID id) {
        patientService.deletePatient(id);
    }

    @PostMapping("/{id}/medical-records")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add medical history record")
    public ApiResponse<MedicalRecordResponse> addMedicalRecord(
            @PathVariable UUID id,
            @Valid @RequestBody CreateMedicalRecordRequest request) {
        return ApiResponse.success("Medical record added", patientService.addMedicalRecord(id, request));
    }

    @GetMapping("/{id}/medical-records")
    @Operation(summary = "Get patient medical history")
    public ApiResponse<Page<MedicalRecordResponse>> getMedicalHistory(
            @PathVariable UUID id,
            @PageableDefault(size = 20) Pageable pageable) {
        return ApiResponse.success(patientService.getMedicalHistory(id, pageable));
    }
}
