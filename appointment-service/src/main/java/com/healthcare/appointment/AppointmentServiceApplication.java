package com.healthcare.appointment;

import com.healthcare.common.config.CommonLibAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Import;

@SpringBootApplication @EnableDiscoveryClient @EnableFeignClients @Import(CommonLibAutoConfiguration.class)
public class AppointmentServiceApplication {
    public static void main(String[] args) { SpringApplication.run(AppointmentServiceApplication.class, args); }
}
