package com.ey.service;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ey.entity.Transaction;
import com.ey.entity.Wallet;
import com.ey.exception.InsufficientBalanceException;
import com.ey.repository.TransactionRepository;
import com.ey.repository.WalletRepository;

import jakarta.validation.Valid;

@Service
public class TransactionService {
	
	Logger logger =LoggerFactory.getLogger(TransactionService.class);
	
	@Autowired
	private TransactionRepository txRepo;
	
	@Autowired
	private WalletRepository walletRepo;
	

	public ResponseEntity<?> credit(@Valid Transaction request) {
		request.setTransactionDate(LocalDate.now());

		Wallet wallet=walletRepo.findById(request.getWallet().getId())
				.orElseThrow(()-> new RuntimeException("wallet not found"));
		wallet.setBalance(wallet.getBalance()+request.getAmount());
		walletRepo.save(wallet);

		
		request.setWallet(wallet);
		
		return new ResponseEntity<>(txRepo.save(request),HttpStatus.CREATED);
				
		
	}

	public ResponseEntity<?> debit(@Valid Transaction request) {
		Wallet wallet=walletRepo.findById(request.getWallet().getId())
				.orElseThrow(()-> new RuntimeException("wallet not found"));
		
		if(wallet.getBalance() < request.getAmount())
			throw new InsufficientBalanceException("insufficient balance");
		wallet.setBalance(wallet.getBalance()-request.getAmount());
		walletRepo.save(wallet);
		
		request.setType("debit");
		request.setStatus("Success");
		request.setTransactionDate(LocalDate.now());
		request.setWallet(wallet);
		return new ResponseEntity<>(txRepo.save(request),HttpStatus.CREATED);

	}


}
