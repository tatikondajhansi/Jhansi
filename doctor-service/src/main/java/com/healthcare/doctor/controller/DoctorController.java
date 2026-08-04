package com.healthcare.doctor.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.doctor.dto.DoctorDto;
import com.healthcare.doctor.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController @RequestMapping("/api/v1/doctors") @RequiredArgsConstructor
public class DoctorController {
    private final DoctorService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<DoctorDto.Response> create(@Valid @RequestBody DoctorDto.CreateRequest req) {
        return ApiResponse.success(service.create(req));
    }
    @GetMapping("/{id}") public ApiResponse<DoctorDto.Response> get(@PathVariable UUID id) { return ApiResponse.success(service.getById(id)); }
    @GetMapping public ApiResponse<Page<DoctorDto.Response>> list(
            @RequestParam(required = false) String specialization, @RequestParam(required = false) String city,
            @PageableDefault(size = 20) Pageable p) { return ApiResponse.success(service.list(specialization, city, p)); }
    @PutMapping("/{id}") public ApiResponse<DoctorDto.Response> update(@PathVariable UUID id, @RequestBody DoctorDto.UpdateRequest req) {
        return ApiResponse.success(service.update(id, req));
    }
    @PostMapping("/{id}/availability") @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Void> availability(@PathVariable UUID id, @Valid @RequestBody DoctorDto.AvailabilityRequest req) {
        service.setAvailability(id, req); return ApiResponse.success(null);
    }
}
