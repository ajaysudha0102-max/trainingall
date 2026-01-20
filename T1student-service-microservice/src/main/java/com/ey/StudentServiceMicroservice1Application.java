package com.ey;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient

public class StudentServiceMicroservice1Application {

	public static void main(String[] args) {
		SpringApplication.run(StudentServiceMicroservice1Application.class, args);
		System.out.println("iam ready");
	}

}
