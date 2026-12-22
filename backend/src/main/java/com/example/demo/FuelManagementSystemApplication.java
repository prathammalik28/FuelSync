package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.example.entites")
public class FuelManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(FuelManagementSystemApplication.class, args);
	}

}
