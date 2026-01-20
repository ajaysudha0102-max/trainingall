package com.ey.sb1.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@GetMapping("/m1")
	public String getProducts() {
		return "List of products";
	
	}
	@PostMapping("/m2")
	public String addProducts() {
		return "add a product";
	
	}
	@PutMapping("/m3")
	public String updateProducts() {
		return "update a product";
	
	}
	@DeleteMapping("/m4")
	public String deleteProducts() {
		return "delete a products";
	
	}
	
	
	
	

}
