package com.ey.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.entity.Wallet;
import com.ey.service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/wallet")
public class WalletController {
	
	@Autowired
	private WalletService walletService;
	@PostMapping
	public ResponseEntity<?> createWallet(@Valid @RequestBody Wallet request){
		return walletService.createWallet(request);
	}
	
	@GetMapping("/balance/{id}")
	public Optional<Wallet> getBalance(@PathVariable Long id)
	{
		return walletService.getBalanceById(id);
	}

}
