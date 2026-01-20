package com.ey.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.Service;
import com.ey.service.Serviceimpl;

@RestController
@RequestMapping("/api/services")
public class serviceController {
	
	@Autowired
	private Serviceimpl service;
	
	@PostMapping
	public Service createService(@RequestBody Service request) {
		return service.createService(request);
	}
	@GetMapping("/get/{id}")
	public Optional<Service> getById(@PathVariable Long id){
		return service.getById(id);
	}
}
