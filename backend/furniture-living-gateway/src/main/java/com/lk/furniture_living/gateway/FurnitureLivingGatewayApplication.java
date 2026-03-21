package com.lk.furniture_living.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/20 22:45
 */
@SpringBootApplication
@EnableDiscoveryClient
public class FurnitureLivingGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(FurnitureLivingGatewayApplication.class, args);
    }
}
