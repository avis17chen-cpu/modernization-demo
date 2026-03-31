package com.kgibank.account.controller;

import com.kgibank.account.exception.AccountNotFoundException;
import com.kgibank.account.model.BalanceResponse;
import com.kgibank.account.model.Transaction;
import com.kgibank.account.service.AccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * AccountController 整合測試
 */
@WebMvcTest(AccountController.class)
class AccountControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private AccountService accountService;
    
    @Test
    void testGetBalance_ValidAccount_Returns200() throws Exception {
        // 模擬服務層回傳
        when(accountService.getBalance("ACC001")).thenReturn(new BigDecimal("50000.00"));
        
        // 執行請求並驗證回應
        mockMvc.perform(get("/api/account/ACC001/balance"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.accountId").value("ACC001"))
                .andExpect(jsonPath("$.balance").value(50000.00))
                .andExpect(jsonPath("$.currency").value("TWD"));
    }
    
    @Test
    void testGetBalance_InvalidAccount_Returns404() throws Exception {
        // 模擬服務層拋出例外
        when(accountService.getBalance("ACC999"))
                .thenThrow(new AccountNotFoundException("ACC999"));
        
        // 執行請求並驗證回應
        mockMvc.perform(get("/api/account/ACC999/balance"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("帳戶不存在"))
                .andExpect(jsonPath("$.accountId").value("ACC999"));
    }
    
    @Test
    void testGetTransactions_ValidAccount_Returns200() throws Exception {
        // 準備測試資料
        List<Transaction> mockTransactions = Arrays.asList(
                new Transaction(
                        LocalDateTime.now().minusDays(1),
                        new BigDecimal("-500"),
                        "ATM 提款",
                        new BigDecimal("50000.00")
                ),
                new Transaction(
                        LocalDateTime.now().minusDays(2),
                        new BigDecimal("3000"),
                        "薪資入帳",
                        new BigDecimal("50500.00")
                ),
                new Transaction(
                        LocalDateTime.now().minusDays(5),
                        new BigDecimal("-1200"),
                        "信用卡繳費",
                        new BigDecimal("47500.00")
                )
        );
        
        // 模擬服務層回傳
        when(accountService.getRecentTransactions("ACC001")).thenReturn(mockTransactions);
        
        // 執行請求並驗證回應
        mockMvc.perform(get("/api/account/ACC001/transactions"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].amount").value(-500))
                .andExpect(jsonPath("$[0].description").value("ATM 提款"))
                .andExpect(jsonPath("$[1].amount").value(3000))
                .andExpect(jsonPath("$[1].description").value("薪資入帳"))
                .andExpect(jsonPath("$[2].amount").value(-1200))
                .andExpect(jsonPath("$[2].description").value("信用卡繳費"));
    }
    
    @Test
    void testGetTransactions_InvalidAccount_Returns404() throws Exception {
        // 模擬服務層拋出例外
        when(accountService.getRecentTransactions("ACC999"))
                .thenThrow(new AccountNotFoundException("ACC999"));
        
        // 執行請求並驗證回應
        mockMvc.perform(get("/api/account/ACC999/transactions"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("帳戶不存在"))
                .andExpect(jsonPath("$.accountId").value("ACC999"));
    }
    
    @Test
    void testGetBalance_ACC002_ReturnsCorrectBalance() throws Exception {
        // 測試 ACC002 帳戶
        when(accountService.getBalance("ACC002")).thenReturn(new BigDecimal("120000.00"));
        
        mockMvc.perform(get("/api/account/ACC002/balance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value("ACC002"))
                .andExpect(jsonPath("$.balance").value(120000.00))
                .andExpect(jsonPath("$.currency").value("TWD"));
    }
    
    @Test
    void testGetBalance_ACC003_ReturnsCorrectBalance() throws Exception {
        // 測試 ACC003 帳戶
        when(accountService.getBalance("ACC003")).thenReturn(new BigDecimal("8500.50"));
        
        mockMvc.perform(get("/api/account/ACC003/balance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value("ACC003"))
                .andExpect(jsonPath("$.balance").value(8500.50))
                .andExpect(jsonPath("$.currency").value("TWD"));
    }
}
