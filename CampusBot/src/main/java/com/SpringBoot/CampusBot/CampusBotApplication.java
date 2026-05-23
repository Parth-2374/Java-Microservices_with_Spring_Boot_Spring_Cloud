package com.SpringBoot.CampusBot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class CampusBotApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampusBotApplication.class, args);
	}

}
