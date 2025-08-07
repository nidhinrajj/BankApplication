package com.demo.CashMachine.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.CashMachine.service.CashService;

@RestController
@RequestMapping("/cash")
public class ATMController {
	
	
	private final CashService cashService;
	public ATMController(CashService cashService) {
		this.cashService = cashService;
	}
	@PostMapping("/loadCash")
	public ResponseEntity<String> loadCash(@RequestBody Map<Integer,Integer> cashDeposits) {
		cashService.deposit(cashDeposits);
		return ResponseEntity.ok("Cash loaded");
	}
	
	@PostMapping("/withdraw/{amount}")
	public ResponseEntity<Map<Integer, Integer>> loadCash(@PathVariable("amount") int amount) {
		return ResponseEntity.ok(cashService.cashWithdrawal(amount));
		
		
	}
	
	@GetMapping("/balance") 
	public int getBalance() {
		return cashService.totalCashAvailable();
		
	}

}
