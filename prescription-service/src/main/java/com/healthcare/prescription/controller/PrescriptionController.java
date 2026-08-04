package com.healthcare.prescription.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.prescription.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.UUID;

@RestController @RequestMapping("/api/v1/prescriptions") @RequiredArgsConstructor
public class PrescriptionController {
    private final PrescriptionService service;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<PrescriptionService.PrescriptionResponse> create(
            @RequestPart("data") PrescriptionService.CreateRequest req,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        return ApiResponse.success(service.create(req, file));
    }
    @GetMapping("/{id}") public ApiResponse<PrescriptionService.PrescriptionResponse> get(@PathVariable UUID id) {
        return ApiResponse.success(service.get(id));
    }
    @GetMapping("/patient/{patientId}") public ApiResponse<Page<PrescriptionService.PrescriptionResponse>> byPatient(
            @PathVariable UUID patientId, @PageableDefault(size = 20) Pageable pg) {
        return ApiResponse.success(service.byPatient(patientId, pg));
    }
}
