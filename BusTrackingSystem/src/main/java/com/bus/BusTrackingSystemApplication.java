package com.bus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * BusTrackingSystemApplication - Spring Boot entry point
 * Replaces the original Main.java console application
 */
@SpringBootApplication
public class BusTrackingSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(BusTrackingSystemApplication.class, args);
    }
}
