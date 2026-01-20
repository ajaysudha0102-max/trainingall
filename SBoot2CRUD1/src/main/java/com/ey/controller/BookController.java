package com.ey.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.model.Book;
import com.ey.model.Employee;
import com.ey.service.BookService;
 
@RestController
@RequestMapping("/book")
public class BookController {
 
	@Autowired
	private BookService bookService;
	
	@PostMapping
	public Book addBook(@RequestBody Book book) {
		return bookService.addBook(book);
	}
	
	@GetMapping
	public List<Book> getAllBooks(){
		return bookService.getAllBooks();
		
	}
	@PutMapping
	public Book updateBook(@RequestBody Book book) {
		
		return bookService.updateBook(book);
	}
	@GetMapping("/{id}")
	public Book getAllBooks(@PathVariable int id){
		return bookService.getBook(id);
		
	}
	@DeleteMapping("/{id}")
	public String delBook(@PathVariable int id){
		return bookService.delBook(id);
		
	}
}