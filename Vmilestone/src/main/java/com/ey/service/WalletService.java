package com.ey.service;

import java.time.LocalDate;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ey.entity.Wallet;
import com.ey.repository.UserRepository;
import com.ey.repository.WalletRepository;

import jakarta.validation.Valid;

@Service
public class WalletService {
	Logger logger =LoggerFactory.getLogger(WalletService.class);
	@Autowired
	private WalletRepository walletRepo;
	
	@Autowired
	private UserRepository userRepo;


	public ResponseEntity<?> createWallet(@Valid Wallet request) {
		
		request.setBalance(0);
		
		request.setStatus("ACTIVE");
		request.setCreatedDate(LocalDate.now());

		Wallet saved= walletRepo.save(request);
		logger.info("wallet created");
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
		
	}

	public Optional<Wallet> getBalanceById(Long id) {
		return walletRepo.findById(id);
	}

}
