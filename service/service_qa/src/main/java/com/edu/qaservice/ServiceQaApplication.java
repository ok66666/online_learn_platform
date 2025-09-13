package com.edu.qaservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan("com.edu")
@MapperScan("com.edu.qaservice.mapper")
public class ServiceQaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceQaApplication.class, args);
    }

}
