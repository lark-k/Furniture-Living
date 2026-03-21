package com.lk.furniture_living.commodity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import javax.swing.*;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2026/3/16 17:28
 */
@EnableDiscoveryClient
@SpringBootApplication
public class FurnitureLivingCommodityApplication {
    public static void main(String[] args) {
        SpringApplication.run(FurnitureLivingCommodityApplication.class, args);
    }
}
