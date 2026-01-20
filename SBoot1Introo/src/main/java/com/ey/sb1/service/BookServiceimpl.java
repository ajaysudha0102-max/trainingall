package com.ey.sb1.service;

import org.springframework.stereotype.Service;

@Service

public class BookServiceimpl  implements BookService{

	public String addBook() {
		return "book added succesfully";
	}

	@Override
	public String getBook() {
		return "got details";
	}

	@Override
	public String updateBook() {
		// TODO Auto-generated method stub
		return "updated succesfully";
	}

	@Override
	public String deleteBook() {
		// TODO Auto-generated method stub
		return "deleted succesfully";
	}

	
	public String getBookById(int id) {
		// TODO Auto-generated method stub
		return "book : " +id+"returned succesfully";
	}



	
	
}
