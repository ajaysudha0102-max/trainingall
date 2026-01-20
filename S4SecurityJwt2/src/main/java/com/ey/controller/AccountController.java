package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ey.config.CurrentUserUtil;

@RestController
public class AccountController {
		
	@Autowired
	private CurrentUserUtil user;
	
	@GetMapping
	public String home() {
		return "Welcome Home"+user.getUser();
	}
	
	@GetMapping("/admin/{id}")
		public String admin(@PathVariable int id) {
			return "Welcome Admin, Id is "+user.getUser();
		}
	
	@GetMapping("/user/{id}")
		public String user(@PathVariable int id) {
			return "Welcome User, Id is "+user.getUser();
		}
	}

