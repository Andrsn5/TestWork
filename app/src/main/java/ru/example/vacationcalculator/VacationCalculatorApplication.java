package ru.example.vacationcalculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for Vacation Pay Calculator.
 * Entry point for the microservice application.
 */
@SpringBootApplication
public class VacationCalculatorApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(VacationCalculatorApplication.class, args);
    }
}
