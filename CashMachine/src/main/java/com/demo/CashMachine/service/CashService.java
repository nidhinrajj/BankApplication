package com.demo.CashMachine.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

import com.demo.CashMachine.exception.ATMException;
import com.demo.CashMachine.model.CashValue;

@Service
public class CashService {
private final Map<Integer, CashValue> cashMap = new TreeMap<>(Collections.reverseOrder());
	
	public synchronized void loadCash(int value, int count) {
		if(value % 10 != 0 || count <= 0) {
			throw new ATMException("Invalid depost notes or count");
		}
		cashMap.putIfAbsent(value, new CashValue(value, 0));
		cashMap.get(value).addNotes(count);
	}
	
	public synchronized Map<Integer, Integer> cashWithdrawal(int withdrawalAmount) {
		if(withdrawalAmount <= 0 || withdrawalAmount % 10 != 0) {
			throw new ATMException("Invalid withdrawal amount");
		}
		Map<Integer, Integer> result = new LinkedHashMap<>();
		int balance =withdrawalAmount;
		List<CashValue> values = new ArrayList<>(cashMap.values());
		
		for(CashValue note : values) {
			if (note.getCount() == 0) continue;
			int noteValue = note.getValue();
			int noOfNotes = Math.min(balance/noteValue, note.getCount());
			if(noOfNotes > 0) {
				result.put(noteValue,noOfNotes);
				balance -= (noOfNotes*noteValue);
			}
			if(balance == 0) break;
		}
		if(balance != 0) {
			throw new ATMException("Amount cannot be dispensed");
		}
		for(Map.Entry<Integer, Integer> m : result.entrySet()) {
			cashMap.get(m.getKey()).removeNotes(m.getValue());
		}
		return result;
	}
	
	public synchronized void deposit(Map<Integer, Integer> cashDeposits ) {
		for(Map.Entry<Integer, Integer> cashCounts : cashDeposits.entrySet()) {
			loadCash(cashCounts.getKey(), cashCounts.getValue());
		}
	}
	
	public synchronized int totalCashAvailable() {
		return cashMap.values().stream()
		.mapToInt(cashValue -> cashValue.getValue()*cashValue.getCount())
		.sum();
	}
}
