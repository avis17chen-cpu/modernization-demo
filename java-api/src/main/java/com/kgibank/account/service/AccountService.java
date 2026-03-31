package com.kgibank.account.service;

import com.kgibank.account.exception.AccountNotFoundException;
import com.kgibank.account.model.Transaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 帳戶服務
 * 
 * 提供帳戶查詢相關的業務邏輯，包含餘額查詢和交易記錄查詢
 */
@Service
public class AccountService {
    
    /**
     * 模擬銀行的帳戶資料
     * 使用靜態 Map 儲存帳戶編號和對應的餘額
     */
    private static final Map<String, BigDecimal> accounts = new HashMap<>();
    
    static {
        accounts.put("ACC001", new BigDecimal("50000.00"));   // 張先生的帳戶
        accounts.put("ACC002", new BigDecimal("120000.00"));  // 李小姐的帳戶
        accounts.put("ACC003", new BigDecimal("8500.50"));    // 王先生的帳戶
    }
    
    /**
     * 查詢帳戶餘額
     * 
     * @param accountId 帳戶編號
     * @return 帳戶餘額，如果帳戶不存在則拋出 AccountNotFoundException
     * @throws AccountNotFoundException 當帳戶不存在時
     */
    public BigDecimal getBalance(String accountId) {
        if (!accountExists(accountId)) {
            throw new AccountNotFoundException(accountId);
        }
        return accounts.get(accountId);
    }
    
    /**
     * 檢查帳戶是否存在
     * 
     * @param accountId 帳戶編號
     * @return true 如果帳戶存在，否則 false
     */
    public boolean accountExists(String accountId) {
        return accounts.containsKey(accountId);
    }
    
    /**
     * 查詢帳戶的最近交易記錄
     * 
     * @param accountId 帳戶編號
     * @return 交易記錄列表（按日期降序排列，最新在前）
     * @throws AccountNotFoundException 當帳戶不存在時
     */
    public List<Transaction> getRecentTransactions(String accountId) {
        if (!accountExists(accountId)) {
            throw new AccountNotFoundException(accountId);
        }
        
        // 回傳模擬的交易記錄（從最新到最舊）
        BigDecimal currentBalance = getBalance(accountId);
        List<Transaction> transactions = new ArrayList<>();
        
        // 交易 1: ATM 提款（最新）
        transactions.add(new Transaction(
            LocalDateTime.now().minusDays(1),
            new BigDecimal("-500"),
            "ATM 提款",
            currentBalance
        ));
        
        // 交易 2: 薪資入帳
        transactions.add(new Transaction(
            LocalDateTime.now().minusDays(2),
            new BigDecimal("3000"),
            "薪資入帳",
            currentBalance.add(new BigDecimal("500"))
        ));
        
        // 交易 3: 信用卡繳費（最舊）
        transactions.add(new Transaction(
            LocalDateTime.now().minusDays(5),
            new BigDecimal("-1200"),
            "信用卡繳費",
            currentBalance.add(new BigDecimal("500")).subtract(new BigDecimal("3000"))
        ));
        
        return transactions;
    }
}
