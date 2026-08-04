package com.healthcare.review.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@FeignClient(name = "doctor-service")
public interface DoctorClient {
    @PutMapping("/api/v1/doctors/{id}")
    Map<String, Object> updateDoctor(@PathVariable UUID id, @RequestBody Map<String, Object> body);
}
