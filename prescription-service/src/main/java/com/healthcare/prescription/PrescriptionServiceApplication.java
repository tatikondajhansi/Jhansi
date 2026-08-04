package com.healthcare.prescription;

import com.healthcare.common.config.CommonLibAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Import;

@SpringBootApplication @EnableDiscoveryClient @Import(CommonLibAutoConfiguration.class)
public class PrescriptionServiceApplication {
    public static void main(String[] args) { SpringApplication.run(PrescriptionServiceApplication.class, args); }
}
