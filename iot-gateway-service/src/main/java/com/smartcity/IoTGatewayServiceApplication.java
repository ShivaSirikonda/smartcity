package com.smartcity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class IoTGatewayServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(IoTGatewayServiceApplication.class, args);
    }
}