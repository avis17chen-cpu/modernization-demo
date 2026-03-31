package com.kgibank.account.exception;

import com.kgibank.account.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全域例外處理器
 * 
 * 統一處理應用程式中的例外，並回傳適當的 HTTP 回應
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    /**
     * 處理帳戶不存在例外
     * 
     * @param ex AccountNotFoundException 例外
     * @return 404 Not Found 回應，包含錯誤訊息和帳戶編號
     */
    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAccountNotFound(AccountNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            "帳戶不存在",
            ex.getAccountId()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    /**
     * 處理一般例外
     * 
     * @param ex Exception 例外
     * @return 500 Internal Server Error 回應
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
            "系統錯誤",
            null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
