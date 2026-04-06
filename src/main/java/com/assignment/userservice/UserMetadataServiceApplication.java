package com.assignment.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class UserMetadataServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserMetadataServiceApplication.class, args);
	}

}
