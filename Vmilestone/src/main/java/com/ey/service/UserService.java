package com.ey.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ey.entity.User;
import com.ey.repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;

	public ResponseEntity<?> createUser(@Valid User request) {
		request.setCreatedDate(LocalDate.now());
		return new ResponseEntity<>(userRepo.save(request),HttpStatus.CREATED);
				
	}

	public ResponseEntity<?> getAllUsers() {
		// TODO Auto-generated method stub
		List<User> users=userRepo.findAll();
				return new ResponseEntity<>(users,HttpStatus.OK);
	}
	
	

}
