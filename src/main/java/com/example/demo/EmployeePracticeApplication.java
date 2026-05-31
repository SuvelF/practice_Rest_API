package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("com.suvel.binding")
public class EmployeePracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeePracticeApplication.class, args);
	}

}
