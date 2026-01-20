package com.ey.service;
 
import java.util.List;

import com.ey.model.Book;
import com.ey.model.Employee;
 
public interface BookService {

	Book addBook(Book book);

	List<Book> getAllBooks();

	Book updateBook(Book book);

	Book getBook(int id);

	String delBook(int id);

 
	
 
}