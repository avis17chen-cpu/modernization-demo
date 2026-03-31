package com.kgibank.account.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Transaction 模型單元測試
 */
class TransactionTest {
    
    @Test
    void testTransactionCreation_WithAllArgsConstructor() {
        // Arrange
        LocalDateTime date = LocalDateTime.now();
        BigDecimal amount = new BigDecimal("-500");
        String description = "ATM 提款";
        BigDecimal balance = new BigDecimal("50000.00");
        
        // Act
        Transaction transaction = new Transaction(date, amount, description, balance);
        
        // Assert
        assertNotNull(transaction);
        assertEquals(date, transaction.getDate());
        assertEquals(amount, transaction.getAmount());
        assertEquals(description, transaction.getDescription());
        assertEquals(balance, transaction.getBalance());
    }
    
    @Test
    void testTransactionCreation_WithNoArgsConstructor() {
        // Act
        Transaction transaction = new Transaction();
        
        // Assert
        assertNotNull(transaction);
        assertNull(transaction.getDate());
        assertNull(transaction.getAmount());
        assertNull(transaction.getDescription());
        assertNull(transaction.getBalance());
    }
    
    @Test
    void testTransactionSetters() {
        // Arrange
        Transaction transaction = new Transaction();
        LocalDateTime date = LocalDateTime.now();
        BigDecimal amount = new BigDecimal("3000");
        String description = "薪資入帳";
        BigDecimal balance = new BigDecimal("53000.00");
        
        // Act
        transaction.setDate(date);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setBalance(balance);
        
        // Assert
        assertEquals(date, transaction.getDate());
        assertEquals(amount, transaction.getAmount());
        assertEquals(description, transaction.getDescription());
        assertEquals(balance, transaction.getBalance());
    }
    
    @Test
    void testTransactionEquality() {
        // Arrange
        LocalDateTime date = LocalDateTime.of(2026, 3, 31, 10, 0);
        BigDecimal amount = new BigDecimal("-500");
        String description = "ATM 提款";
        BigDecimal balance = new BigDecimal("50000.00");
        
        Transaction transaction1 = new Transaction(date, amount, description, balance);
        Transaction transaction2 = new Transaction(date, amount, description, balance);
        
        // Assert
        assertEquals(transaction1, transaction2);
        assertEquals(transaction1.hashCode(), transaction2.hashCode());
    }
    
    @Test
    void testTransactionToString() {
        // Arrange
        LocalDateTime date = LocalDateTime.now();
        BigDecimal amount = new BigDecimal("-500");
        String description = "ATM 提款";
        BigDecimal balance = new BigDecimal("50000.00");
        
        Transaction transaction = new Transaction(date, amount, description, balance);
        
        // Act
        String toString = transaction.toString();
        
        // Assert
        assertNotNull(toString);
        assertTrue(toString.contains("Transaction"));
        assertTrue(toString.contains("amount"));
        assertTrue(toString.contains("description"));
    }
    
    @Test
    void testTransactionWithNegativeAmount() {
        // Arrange & Act
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            new BigDecimal("-1200"),
            "信用卡繳費",
            new BigDecimal("48800.00")
        );
        
        // Assert
        assertTrue(transaction.getAmount().compareTo(BigDecimal.ZERO) < 0);
    }
    
    @Test
    void testTransactionWithPositiveAmount() {
        // Arrange & Act
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            new BigDecimal("3000"),
            "薪資入帳",
            new BigDecimal("53000.00")
        );
        
        // Assert
        assertTrue(transaction.getAmount().compareTo(BigDecimal.ZERO) > 0);
    }
    
    @Test
    void testTransactionWithZeroAmount() {
        // Arrange & Act
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            BigDecimal.ZERO,
            "餘額查詢",
            new BigDecimal("50000.00")
        );
        
        // Assert
        assertEquals(0, transaction.getAmount().compareTo(BigDecimal.ZERO));
    }
}
