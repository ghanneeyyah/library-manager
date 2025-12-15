package com.example.library_auth_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class LibraryAuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryAuthServiceApplication.class, args);
	}

}
