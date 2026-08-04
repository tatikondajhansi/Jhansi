package com.healthcare.search.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/v1/search") @RequiredArgsConstructor
public class SearchController {
    private final SearchService service;

    @GetMapping("/doctors")
    public ApiResponse<Map<String, Object>> search(
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) String city,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.success(service.searchDoctors(specialization, city, page, size));
    }

    @PostMapping("/doctors/nearby")
    public ApiResponse<List<SearchService.DoctorDistance>> nearby(
            @RequestParam double lat, @RequestParam double lon, @RequestParam(defaultValue = "50") double maxKm,
            @RequestBody List<SearchService.DoctorLocation> doctors) {
        return ApiResponse.success(service.nearbyDoctors(lat, lon, doctors, maxKm));
    }
}
