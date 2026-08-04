package com.healthcare.appointment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@FeignClient(name = "doctor-service", fallback = DoctorClientFallback.class)
public interface DoctorClient {
    @GetMapping("/api/v1/doctors/{id}") Map<String, Object> getDoctor(@PathVariable UUID id);
}
