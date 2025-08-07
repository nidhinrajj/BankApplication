package com.demo.CashMachine.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.demo.CashMachine.exception.ATMException;

class CashServiceTest {

    private CashService cashService;

    @BeforeEach
    void setup() {
        cashService = new CashService();
        cashService.loadCash(10, 10);
        cashService.loadCash(50, 10);
        cashService.loadCash(20, 10);
    }

    @Test
    void testCashWithdrawalSuccess() {
        int amount = 30;
        Map<Integer, Integer> expected = new LinkedHashMap<>();
        expected.put(20, 1);
        expected.put(10, 1);

        Map<Integer, Integer> result = cashService.cashWithdrawal(amount);
        assertEquals(expected, result);
    }

    @Test
    void testCashWithdrawalExactMatch() {
        int amount = 50;
        Map<Integer, Integer> result = cashService.cashWithdrawal(amount);
        assertEquals(2, result.get(2000));
        assertFalse(result.containsKey(500));
    }

    @Test
    void testCashWithdrawalInvalidAmount() {
        ATMException exception = assertThrows(ATMException.class, () -> {
            cashService.cashWithdrawal(2555);
        });

        assertEquals("Invalid withdrawal amount", exception.getMessage());
    }

    @Test
    void testCashWithdrawalInsufficientCash() {
        ATMException exception = assertThrows(ATMException.class, () -> {
            cashService.cashWithdrawal(10000); // More than what was loaded
        });

        assertEquals("Amount cannot be dispensed", exception.getMessage());
    }

    @Test
    void testCashWithdrawalWithZeroAmount() {
        ATMException exception = assertThrows(ATMException.class, () -> {
            cashService.cashWithdrawal(0);
        });

        assertEquals("Invalid withdrawal amount", exception.getMessage());
    }

}
