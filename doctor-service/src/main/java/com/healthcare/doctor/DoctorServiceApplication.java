package com.healthcare.doctor;

import com.healthcare.common.config.CommonLibAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@EnableDiscoveryClient
@EnableCaching
@Import(CommonLibAutoConfiguration.class)
public class DoctorServiceApplication {
    public static void main(String[] args) { SpringApplication.run(DoctorServiceApplication.class, args); }
}
