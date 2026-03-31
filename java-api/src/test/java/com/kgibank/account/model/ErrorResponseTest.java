package com.kgibank.account.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ErrorResponse 模型單元測試
 */
class ErrorResponseTest {
    
    @Test
    void testErrorResponseCreation_WithAllArgsConstructor() {
        // Arrange
        String error = "帳戶不存在";
        String accountId = "ACC999";
        
        // Act
        ErrorResponse response = new ErrorResponse(error, accountId);
        
        // Assert
        assertNotNull(response);
        assertEquals(error, response.getError());
        assertEquals(accountId, response.getAccountId());
    }
    
    @Test
    void testErrorResponseCreation_WithNoArgsConstructor() {
        // Act
        ErrorResponse response = new ErrorResponse();
        
        // Assert
        assertNotNull(response);
        assertNull(response.getError());
        assertNull(response.getAccountId());
    }
    
    @Test
    void testErrorResponseSetters() {
        // Arrange
        ErrorResponse response = new ErrorResponse();
        String error = "系統錯誤";
        String accountId = "ACC001";
        
        // Act
        response.setError(error);
        response.setAccountId(accountId);
        
        // Assert
        assertEquals(error, response.getError());
        assertEquals(accountId, response.getAccountId());
    }
    
    @Test
    void testErrorResponseEquality() {
        // Arrange
        ErrorResponse response1 = new ErrorResponse("帳戶不存在", "ACC999");
        ErrorResponse response2 = new ErrorResponse("帳戶不存在", "ACC999");
        
        // Assert
        assertEquals(response1, response2);
        assertEquals(response1.hashCode(), response2.hashCode());
    }
    
    @Test
    void testErrorResponseToString() {
        // Arrange
        ErrorResponse response = new ErrorResponse("帳戶不存在", "ACC999");
        
        // Act
        String toString = response.toString();
        
        // Assert
        assertNotNull(toString);
        assertTrue(toString.contains("ErrorResponse"));
        assertTrue(toString.contains("error"));
        assertTrue(toString.contains("accountId"));
    }
    
    @Test
    void testErrorResponseWithNullAccountId() {
        // Arrange & Act
        ErrorResponse response = new ErrorResponse("系統錯誤", null);
        
        // Assert
        assertEquals("系統錯誤", response.getError());
        assertNull(response.getAccountId());
    }
    
    @Test
    void testErrorResponseWithDifferentErrors() {
        // Arrange & Act
        ErrorResponse response1 = new ErrorResponse("帳戶不存在", "ACC999");
        ErrorResponse response2 = new ErrorResponse("系統錯誤", null);
        
        // Assert
        assertNotEquals(response1, response2);
    }
    
    @Test
    void testErrorResponseForAccountNotFound() {
        // Arrange & Act
        ErrorResponse response = new ErrorResponse("帳戶不存在", "INVALID_ACC");
        
        // Assert
        assertEquals("帳戶不存在", response.getError());
        assertEquals("INVALID_ACC", response.getAccountId());
    }
    
    @Test
    void testErrorResponseForSystemError() {
        // Arrange & Act
        ErrorResponse response = new ErrorResponse("系統錯誤", null);
        
        // Assert
        assertEquals("系統錯誤", response.getError());
        assertNull(response.getAccountId());
    }
}
