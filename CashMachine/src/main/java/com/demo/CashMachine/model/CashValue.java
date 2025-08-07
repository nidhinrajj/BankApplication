package com.demo.CashMachine.model;

import com.demo.CashMachine.exception.ATMException;

public class CashValue {
	
	private final int noteValue;
	private int noteCount;
	public int getCount() {
		return noteCount;
	}
	public void setCount(int noteCount) {
		this.noteCount = noteCount;
	}
	public int getValue() {
		return noteValue;
	}
	public CashValue(int noteValue, int noteCount) {
		if(noteValue % 10 != 0) {
			throw new ATMException("Cash value not supported");
		}
		this.noteValue = noteValue;
		this.noteCount = noteCount;
	}
	
	public void addNotes(int num) {
		noteCount += num;
	}
	
	public void removeNotes(int num) {
		if(num > noteCount) {
			throw new ATMException("Insufficient Notes for "+noteValue);
		}
		noteCount -= num;
	}
	
}