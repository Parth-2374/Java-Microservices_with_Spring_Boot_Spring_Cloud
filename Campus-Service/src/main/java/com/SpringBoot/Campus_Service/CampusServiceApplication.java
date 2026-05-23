package com.SpringBoot.Campus_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CampusServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampusServiceApplication.class, args);
	}

}
