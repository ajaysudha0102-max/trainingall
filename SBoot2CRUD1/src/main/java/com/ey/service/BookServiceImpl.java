package com.ey.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.model.Book;
import com.ey.model.Employee;
import com.ey.repository.BookRepository;
import com.ey.repository.EmployeeRepository;
 
@Service
public class BookServiceImpl implements BookService{
 
	@Autowired
	private BookRepository bookRepo;

	@Override
	public Book addBook(Book book) {
		return bookRepo.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
		 return bookRepo.findAll();

	}

	@Override
	public Book updateBook(Book book) {
		return bookRepo.save(book);
	}

	@Override
	public Book getBook(int id) {
		return bookRepo.findById(id).get();

	}

	@Override
	public String delBook(int id) {
		if(bookRepo.findById(id).isPresent()) {
			
			
			 bookRepo.deleteById(id);
			return "deletd book";
			}
			else 
				return "record not found";
						}
	 
	}

	

 
