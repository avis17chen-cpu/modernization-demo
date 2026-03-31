package com.kgibank.account.exception;

import com.kgibank.account.model.ErrorResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

/**
 * GlobalExceptionHandler 單元測試
 * 使用 Mockito 進行測試
 */
@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {
    
    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;
    
    @Test
    void testHandleAccountNotFound_ReturnsNotFoundStatus() {
        // Arrange
        String accountId = "ACC999";
        AccountNotFoundException exception = new AccountNotFoundException(accountId);
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleAccountNotFound(exception);
        
        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
    
    @Test
    void testHandleAccountNotFound_ReturnsCorrectErrorMessage() {
        // Arrange
        String accountId = "ACC999";
        AccountNotFoundException exception = new AccountNotFoundException(accountId);
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleAccountNotFound(exception);
        
        // Assert
        assertNotNull(response.getBody());
        assertEquals("帳戶不存在", response.getBody().getError());
        assertEquals(accountId, response.getBody().getAccountId());
    }
    
    @Test
    void testHandleAccountNotFound_WithDifferentAccountId() {
        // Arrange
        String accountId = "INVALID_ACC";
        AccountNotFoundException exception = new AccountNotFoundException(accountId);
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleAccountNotFound(exception);
        
        // Assert
        assertNotNull(response.getBody());
        assertEquals("帳戶不存在", response.getBody().getError());
        assertEquals("INVALID_ACC", response.getBody().getAccountId());
    }
    
    @Test
    void testHandleGeneralException_ReturnsInternalServerError() {
        // Arrange
        Exception exception = new RuntimeException("測試例外");
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGeneralException(exception);
        
        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
    
    @Test
    void testHandleGeneralException_ReturnsCorrectErrorMessage() {
        // Arrange
        Exception exception = new RuntimeException("測試例外");
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGeneralException(exception);
        
        // Assert
        assertNotNull(response.getBody());
        assertEquals("系統錯誤", response.getBody().getError());
        assertNull(response.getBody().getAccountId());
    }
    
    @Test
    void testHandleGeneralException_WithNullPointerException() {
        // Arrange
        Exception exception = new NullPointerException("空指標例外");
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGeneralException(exception);
        
        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("系統錯誤", response.getBody().getError());
    }
    
    @Test
    void testHandleGeneralException_WithIllegalArgumentException() {
        // Arrange
        Exception exception = new IllegalArgumentException("非法參數");
        
        // Act
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGeneralException(exception);
        
        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("系統錯誤", response.getBody().getError());
    }
}
