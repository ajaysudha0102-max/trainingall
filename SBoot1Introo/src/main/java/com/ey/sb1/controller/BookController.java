package com.ey.sb1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ey.sb1.service.BookService;

@RestController
@RequestMapping("/book")
public class BookController {
	
	@Autowired
	private BookService bookservice;
	
	@PostMapping
	public String addProducts() {
		
		return bookservice.addBook();
	
	}
	
	@GetMapping
	public String getProducts() {
		return bookservice.getBook();
	}
	@GetMapping()
//	public String getProductsById(@RequestParam int id) {
//		return bookservice.getBookById();
//	}
	
	@PutMapping
	public String updateProducts() {
		return bookservice.updateBook();
	
	}
	@DeleteMapping
	public String deleteProducts() {
		return bookservice.deleteBook();
	
	}
	
	
	
	

}
