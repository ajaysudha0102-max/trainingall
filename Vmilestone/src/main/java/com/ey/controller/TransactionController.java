package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.Transaction;
import com.ey.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
	
	@Autowired
	private TransactionService txService;
	
	@PostMapping("/credit")
	public ResponseEntity<?> credit(@Valid @RequestBody Transaction request){
		return txService.credit(request);
	}
	
	@PostMapping("/debit")
	public ResponseEntity<?> debit(@Valid @RequestBody Transaction request){
		return txService.debit(request);
	}
	

}
