package com.healthcare.search.service;

import com.healthcare.search.client.DoctorClient;
import com.healthcare.search.integration.GoogleMapsService;
import lombok.*;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.*;

@Service @RequiredArgsConstructor
public class SearchService {
    private final DoctorClient doctorClient;
    private final GoogleMapsService maps;

    @Cacheable("doctorSearch")
    public Map<String, Object> searchDoctors(String specialization, String city, int page, int size) {
        return doctorClient.listDoctors(specialization, city, page, size);
    }

    public List<DoctorDistance> nearbyDoctors(double lat, double lon, List<DoctorLocation> doctors, double maxKm) {
        return doctors.stream()
                .map(d -> new DoctorDistance(d.id(), d.name(), maps.distanceKm(lat, lon, d.lat(), d.lon())))
                .filter(d -> d.distanceKm() <= maxKm)
                .sorted(Comparator.comparingDouble(DoctorDistance::distanceKm))
                .toList();
    }

    public record DoctorLocation(UUID id, String name, double lat, double lon) {}
    public record DoctorDistance(UUID id, String name, double distanceKm) {}
}
