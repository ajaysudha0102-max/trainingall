package com.ey;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
@EnableFeignClients
@SpringBootApplication
public class MilestoneCustomerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MilestoneCustomerApplication.class, args);
	}

}
