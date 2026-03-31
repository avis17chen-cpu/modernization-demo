package com.kgibank.account;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * 凱基銀行帳戶查詢 API 主程式
 * 
 * Spring Boot 應用程式進入點
 */
@SpringBootApplication
public class AccountApplication {
    
    /**
     * 應用程式主方法
     * 
     * @param args 命令列參數
     */
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(AccountApplication.class, args);
        
        // 輸出啟動訊息
        String port = context.getEnvironment().getProperty("server.port", "8080");
        System.out.println("========================================");
        System.out.println("凱基銀行帳戶查詢 API (Java Spring Boot) 已啟動");
        System.out.println("API 端點：http://localhost:" + port);
        System.out.println("測試：curl http://localhost:" + port + "/api/account/ACC001/balance");
        System.out.println("========================================");
    }
}
