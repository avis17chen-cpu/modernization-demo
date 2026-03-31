package com.kgibank.account.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BalanceResponse 模型單元測試
 */
class BalanceResponseTest {
    
    @Test
    void testBalanceResponseCreation_WithAllArgsConstructor() {
        // Arrange
        String accountId = "ACC001";
        BigDecimal balance = new BigDecimal("50000.00");
        String currency = "TWD";
        
        // Act
        BalanceResponse response = new BalanceResponse(accountId, balance, currency);
        
        // Assert
        assertNotNull(response);
        assertEquals(accountId, response.getAccountId());
        assertEquals(balance, response.getBalance());
        assertEquals(currency, response.getCurrency());
    }
    
    @Test
    void testBalanceResponseCreation_WithNoArgsConstructor() {
        // Act
        BalanceResponse response = new BalanceResponse();
        
        // Assert
        assertNotNull(response);
        assertNull(response.getAccountId());
        assertNull(response.getBalance());
        assertNull(response.getCurrency());
    }
    
    @Test
    void testBalanceResponseSetters() {
        // Arrange
        BalanceResponse response = new BalanceResponse();
        String accountId = "ACC002";
        BigDecimal balance = new BigDecimal("120000.00");
        String currency = "TWD";
        
        // Act
        response.setAccountId(accountId);
        response.setBalance(balance);
        response.setCurrency(currency);
        
        // Assert
        assertEquals(accountId, response.getAccountId());
        assertEquals(balance, response.getBalance());
        assertEquals(currency, response.getCurrency());
    }
    
    @Test
    void testBalanceResponseEquality() {
        // Arrange
        BalanceResponse response1 = new BalanceResponse("ACC001", new BigDecimal("50000.00"), "TWD");
        BalanceResponse response2 = new BalanceResponse("ACC001", new BigDecimal("50000.00"), "TWD");
        
        // Assert
        assertEquals(response1, response2);
        assertEquals(response1.hashCode(), response2.hashCode());
    }
    
    @Test
    void testBalanceResponseToString() {
        // Arrange
        BalanceResponse response = new BalanceResponse("ACC001", new BigDecimal("50000.00"), "TWD");
        
        // Act
        String toString = response.toString();
        
        // Assert
        assertNotNull(toString);
        assertTrue(toString.contains("BalanceResponse"));
        assertTrue(toString.contains("accountId"));
        assertTrue(toString.contains("balance"));
        assertTrue(toString.contains("currency"));
    }
    
    @Test
    void testBalanceResponseWithDifferentAccounts() {
        // Arrange & Act
        BalanceResponse response1 = new BalanceResponse("ACC001", new BigDecimal("50000.00"), "TWD");
        BalanceResponse response2 = new BalanceResponse("ACC002", new BigDecimal("120000.00"), "TWD");
        BalanceResponse response3 = new BalanceResponse("ACC003", new BigDecimal("8500.50"), "TWD");
        
        // Assert
        assertNotEquals(response1, response2);
        assertNotEquals(response2, response3);
        assertNotEquals(response1, response3);
    }
    
    @Test
    void testBalanceResponseWithDecimalBalance() {
        // Arrange & Act
        BalanceResponse response = new BalanceResponse("ACC003", new BigDecimal("8500.50"), "TWD");
        
        // Assert
        assertEquals(new BigDecimal("8500.50"), response.getBalance());
        assertEquals(0, response.getBalance().compareTo(new BigDecimal("8500.50")));
    }
    
    @Test
    void testBalanceResponseCurrencyIsAlwaysTWD() {
        // Arrange & Act
        BalanceResponse response1 = new BalanceResponse("ACC001", new BigDecimal("50000.00"), "TWD");
        BalanceResponse response2 = new BalanceResponse("ACC002", new BigDecimal("120000.00"), "TWD");
        
        // Assert
        assertEquals("TWD", response1.getCurrency());
        assertEquals("TWD", response2.getCurrency());
    }
}
