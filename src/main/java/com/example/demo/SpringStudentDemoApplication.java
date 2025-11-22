package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStudentDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringStudentDemoApplication.class, args);
        System.out.println("Server is running at http://localhost:8080");
    }
}

