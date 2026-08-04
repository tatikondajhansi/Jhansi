package com.healthcare.prescription.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.UUID;

@Slf4j @Service
public class S3StorageService {
    @Value("${aws.s3.bucket:healthcare-prescriptions}") private String bucket;
    @Value("${aws.s3.region:us-east-1}") private String region;

    public String upload(UUID prescriptionId, MultipartFile file) {
        String key = "prescriptions/" + prescriptionId + "/" + file.getOriginalFilename();
        log.info("S3 upload bucket={} region={} key={}", bucket, region, key);
        return "https://" + bucket + ".s3." + region + ".amazonaws.com/" + key;
    }
}
