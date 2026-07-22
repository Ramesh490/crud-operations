package com.example.crud.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example")
public class CrudOpApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrudOpApplication.class, args);
    }
}