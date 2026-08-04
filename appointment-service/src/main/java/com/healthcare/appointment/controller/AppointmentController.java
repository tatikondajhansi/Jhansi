package com.healthcare.appointment.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.appointment.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController @RequestMapping("/api/v1/appointments") @RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<AppointmentService.AppointmentResponse> create(@Valid @RequestBody AppointmentService.CreateRequest req) {
        return ApiResponse.success(service.create(req));
    }
    @GetMapping("/{id}") public ApiResponse<AppointmentService.AppointmentResponse> get(@PathVariable UUID id) { return ApiResponse.success(service.get(id)); }
    @GetMapping("/patient/{patientId}") public ApiResponse<Page<AppointmentService.AppointmentResponse>> byPatient(
            @PathVariable UUID patientId, @PageableDefault(size = 20) Pageable p) { return ApiResponse.success(service.byPatient(patientId, p)); }
    @PutMapping("/{id}/cancel") public ApiResponse<AppointmentService.AppointmentResponse> cancel(@PathVariable UUID id, @RequestParam String reason) {
        return ApiResponse.success(service.cancel(id, reason));
    }
}
