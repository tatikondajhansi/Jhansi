package com.healthcare.search.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j @Service
public class GoogleMapsService {
    @Value("${google.maps.api-key:demo}") private String apiKey;

    public double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        log.debug("Google Maps distance calc apiKey={}***", apiKey.substring(0, Math.min(4, apiKey.length())));
        double R = 6371, dLat = Math.toRadians(lat2 - lat1), dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2)*Math.sin(dLat/2) + Math.cos(Math.toRadians(lat1))*Math.cos(Math.toRadians(lat2))*Math.sin(dLon/2)*Math.sin(dLon/2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
    }
}
