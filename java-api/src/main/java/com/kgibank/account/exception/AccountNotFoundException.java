package com.kgibank.account.exception;

import lombok.Getter;

/**
 * 帳戶不存在例外
 * 
 * 當查詢的帳戶編號不存在時拋出此例外
 */
@Getter
public class AccountNotFoundException extends RuntimeException {
    
    /**
     * 不存在的帳戶編號
     */
    private final String accountId;
    
    /**
     * 建構子
     * 
     * @param accountId 不存在的帳戶編號
     */
    public AccountNotFoundException(String accountId) {
        super("帳戶不存在: " + accountId);
        this.accountId = accountId;
    }
}
