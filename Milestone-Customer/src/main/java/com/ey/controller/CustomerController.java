package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.Customer;
import com.ey.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	
	@Autowired
	private CustomerService cservice;
	

	@PostMapping 
	public Customer addcust(@RequestBody Customer request) {
		return cservice.addCustomer(request);
	}
	
	
	
	
}
