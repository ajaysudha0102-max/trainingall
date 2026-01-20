package com.ey.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/admin/{id}")
	public String admin(@PathVariable int id) {
		return "Welcome admin: id is"+ id;
	}

	@GetMapping("/user/{id}")
	public String user(@PathVariable int id) {
		return "Welcome user:" + id;
	}
	@GetMapping("/home")
	public String home() {
		return "welcome home";
	}

}
