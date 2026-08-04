package com.healthcare.appointment.client;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.UUID;

@Component
public class DoctorClientFallback implements DoctorClient {
    @Override public Map<String, Object> getDoctor(UUID id) { return Map.of("active", true); }
}
