package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.User;
import com.ey.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	@PostMapping
	public ResponseEntity<?> createUser(@Valid @RequestBody User request){
		return userService.createUser(request);
	}
	@GetMapping
	public ResponseEntity<?> getAllUsers(){
		return userService.getAllUsers();
	}

}
