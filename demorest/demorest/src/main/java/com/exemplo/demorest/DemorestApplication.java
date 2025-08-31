package com.exemplo.demorest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.exemplo.demorest.repository")
public class DemorestApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemorestApplication.class, args);
    }
}