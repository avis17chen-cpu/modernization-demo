package com.kgibank.account.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 錯誤回應 DTO
 * 
 * 用於封裝 API 錯誤回應資料
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    
    /**
     * 錯誤訊息
     */
    private String error;
    
    /**
     * 相關的帳戶編號
     */
    private String accountId;
}
