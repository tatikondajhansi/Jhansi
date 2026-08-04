package com.healthcare.review.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.review.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController @RequestMapping("/api/v1/reviews") @RequiredArgsConstructor
public class ReviewController {
    private final ReviewService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ReviewService.ReviewResponse> create(@Valid @RequestBody ReviewService.CreateRequest req) {
        return ApiResponse.success(service.create(req));
    }
    @GetMapping("/doctor/{doctorId}") public ApiResponse<Page<ReviewService.ReviewResponse>> byDoctor(
            @PathVariable UUID doctorId, @PageableDefault(size = 20) Pageable p) {
        return ApiResponse.success(service.byDoctor(doctorId, p));
    }
    @GetMapping("/doctor/{doctorId}/rating") public ApiResponse<Double> avgRating(@PathVariable UUID doctorId) {
        return ApiResponse.success(service.avgRating(doctorId));
    }
}
