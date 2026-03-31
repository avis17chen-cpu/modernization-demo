package com.kgibank.account.service;

import com.kgibank.account.exception.AccountNotFoundException;
import com.kgibank.account.model.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * AccountService 單元測試
 */
@SpringBootTest
class AccountServiceTest {
    
    @Autowired
    private AccountService accountService;
    
    @Test
    void testGetBalance_ValidAccount_ReturnsCorrectBalance() {
        // ACC001 應該回傳 50000.00
        BigDecimal balance = accountService.getBalance("ACC001");
        assertEquals(new BigDecimal("50000.00"), balance);
        
        // ACC002 應該回傳 120000.00
        balance = accountService.getBalance("ACC002");
        assertEquals(new BigDecimal("120000.00"), balance);
        
        // ACC003 應該回傳 8500.50
        balance = accountService.getBalance("ACC003");
        assertEquals(new BigDecimal("8500.50"), balance);
    }
    
    @Test
    void testGetBalance_InvalidAccount_ThrowsException() {
        // 查詢不存在的帳戶應該拋出 AccountNotFoundException
        assertThrows(AccountNotFoundException.class, () -> {
            accountService.getBalance("ACC999");
        });
    }
    
    @Test
    void testAccountExists_ValidAccount_ReturnsTrue() {
        assertTrue(accountService.accountExists("ACC001"));
        assertTrue(accountService.accountExists("ACC002"));
        assertTrue(accountService.accountExists("ACC003"));
    }
    
    @Test
    void testAccountExists_InvalidAccount_ReturnsFalse() {
        assertFalse(accountService.accountExists("ACC999"));
        assertFalse(accountService.accountExists("INVALID"));
    }
    
    @Test
    void testGetRecentTransactions_ValidAccount_ReturnsThreeTransactions() {
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // 應該回傳 3 筆交易記錄
        assertEquals(3, transactions.size());
        
        // 驗證第一筆交易（最新）
        Transaction firstTransaction = transactions.get(0);
        assertEquals(new BigDecimal("-500"), firstTransaction.getAmount());
        assertEquals("ATM 提款", firstTransaction.getDescription());
        
        // 驗證第二筆交易
        Transaction secondTransaction = transactions.get(1);
        assertEquals(new BigDecimal("3000"), secondTransaction.getAmount());
        assertEquals("薪資入帳", secondTransaction.getDescription());
        
        // 驗證第三筆交易（最舊）
        Transaction thirdTransaction = transactions.get(2);
        assertEquals(new BigDecimal("-1200"), thirdTransaction.getAmount());
        assertEquals("信用卡繳費", thirdTransaction.getDescription());
    }
    
    @Test
    void testGetRecentTransactions_InvalidAccount_ThrowsException() {
        // 查詢不存在的帳戶應該拋出 AccountNotFoundException
        assertThrows(AccountNotFoundException.class, () -> {
            accountService.getRecentTransactions("ACC999");
        });
    }
    
    @Test
    void testGetRecentTransactions_TransactionsHaveValidDates() {
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // 所有交易都應該有日期
        for (Transaction transaction : transactions) {
            assertNotNull(transaction.getDate());
        }
    }
    
    @Test
    void testGetRecentTransactions_TransactionsHaveValidBalances() {
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // 所有交易都應該有餘額
        for (Transaction transaction : transactions) {
            assertNotNull(transaction.getBalance());
            assertTrue(transaction.getBalance().compareTo(BigDecimal.ZERO) >= 0);
        }
    }
}
