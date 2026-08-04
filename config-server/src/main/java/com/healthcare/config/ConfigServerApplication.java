package com.healthcare.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

/**
 * Central configuration server providing environment-specific properties
 * to all microservices via Spring Cloud Config.
 *
 * <p>Configuration files are stored in the native classpath repository
 * under {@code config-repo/} for local development. In production,
 * switch to Git-backed config by updating application.yml.</p>
 */
@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConfigServerApplication.class, args);
    }
}
