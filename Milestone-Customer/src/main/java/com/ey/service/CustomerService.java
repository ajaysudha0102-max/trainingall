package com.ey.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.Repository.CustomerRepository;
import com.ey.entity.Customer;
@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepo;

	public Customer addCustomer(Customer request) {
		return customerRepo.save(request);
	}

	public Optional<Customer> getById(Long id) {
		return customerRepo.getById(id);
	}

	

	
	
	

}
