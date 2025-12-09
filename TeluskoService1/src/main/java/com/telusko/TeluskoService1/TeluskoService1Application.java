package com.telusko.TeluskoService1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class TeluskoService1Application {

	public static void main(String[] args) {
		SpringApplication.run(TeluskoService1Application.class, args);
	}

}
