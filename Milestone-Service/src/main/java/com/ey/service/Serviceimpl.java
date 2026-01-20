package com.ey.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.Repository.ServiceRepository;

@Service
public class Serviceimpl {
	
	@Autowired
	private ServiceRepository serviceRepo;

	public com.ey.entity.Service createService(com.ey.entity.Service request) {
		// TODO Auto-generated method stub
		return serviceRepo.save(request);
	}

	public Optional<com.ey.entity.Service> getById(Long id) {
		// TODO Auto-generated method stub
		return serviceRepo.findById(id);
	}

}
