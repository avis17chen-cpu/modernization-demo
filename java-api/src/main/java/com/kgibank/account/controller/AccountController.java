package com.kgibank.account.controller;

import com.kgibank.account.model.BalanceResponse;
import com.kgibank.account.model.Transaction;
import com.kgibank.account.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 帳戶控制器
 * 
 * 提供帳戶查詢相關的 REST API 端點
 */
@RestController
@RequestMapping("/api/account")
@CrossOrigin(origins = "*")
public class AccountController {
    
    private final AccountService accountService;
    
    /**
     * 建構子注入
     * 
     * @param accountService 帳戶服務
     */
    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    
    /**
     * 查詢帳戶餘額
     * 
     * @param accountId 帳戶編號
     * @return 200 OK - 包含帳戶編號、餘額和貨幣代碼
     *         404 Not Found - 帳戶不存在
     */
    @GetMapping("/{accountId}/balance")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable String accountId) {
        BigDecimal balance = accountService.getBalance(accountId);
        BalanceResponse response = new BalanceResponse(accountId, balance, "TWD");
        return ResponseEntity.ok(response);
    }
    
    /**
     * 查詢帳戶交易記錄
     * 
     * @param accountId 帳戶編號
     * @return 200 OK - 交易記錄列表（按日期降序排列）
     *         404 Not Found - 帳戶不存在
     */
    @GetMapping("/{accountId}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountId) {
        List<Transaction> transactions = accountService.getRecentTransactions(accountId);
        return ResponseEntity.ok(transactions);
    }
}
