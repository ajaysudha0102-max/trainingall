package com.ey.controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ey.dto.SignUpRequest;
import com.ey.model.Authority;
import com.ey.model.User;
import com.ey.repository.UserRepository;

@RestController
public class SignUpController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired 
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/signup")
	public String registerUser(@RequestBody SignUpRequest request) {
		if(userRepo.existsById(request.getUsername())) {
			return "username already exists";
		}
		User user=new User();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setEnabled("True");
		user.setProvider("Jdbc");
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		
		Authority authority = new Authority();
		authority.setAuthority(request.getRole());
		authority.setUser(user);
		user.setAuthorities(Set.of(authority));
		
		userRepo.save(user);
		return "user registered succesfully";
	}

}
