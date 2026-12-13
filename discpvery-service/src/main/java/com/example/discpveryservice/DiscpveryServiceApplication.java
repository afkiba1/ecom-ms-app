package com.example.discpveryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DiscpveryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscpveryServiceApplication.class, args);
	}

}
