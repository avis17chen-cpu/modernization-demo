package com.kgibank.account.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 帳戶餘額查詢回應 DTO
 * 
 * 用於封裝帳戶餘額查詢的 API 回應資料
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BalanceResponse {
    
    /**
     * 帳戶編號
     */
    private String accountId;
    
    /**
     * 帳戶餘額
     */
    private BigDecimal balance;
    
    /**
     * 貨幣代碼（固定為 TWD）
     */
    private String currency;
}
