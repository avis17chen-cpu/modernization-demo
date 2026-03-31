package com.kgibank.account.service;

import com.kgibank.account.exception.AccountNotFoundException;
import com.kgibank.account.model.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * AccountService 純單元測試
 * 使用 JUnit 5 和 Mockito 進行測試
 * 不依賴 Spring Context，測試執行速度更快
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("AccountService 單元測試")
class AccountServiceUnitTest {
    
    @InjectMocks
    private AccountService accountService;
    
    @BeforeEach
    void setUp() {
        // 每個測試前的初始化（如果需要）
    }
    
    @Test
    @DisplayName("查詢 ACC001 帳戶餘額應回傳 50000.00")
    void testGetBalance_ACC001_Returns50000() {
        // Arrange
        String accountId = "ACC001";
        BigDecimal expectedBalance = new BigDecimal("50000.00");
        
        // Act
        BigDecimal actualBalance = accountService.getBalance(accountId);
        
        // Assert
        assertNotNull(actualBalance, "餘額不應為 null");
        assertEquals(expectedBalance, actualBalance, "ACC001 餘額應為 50000.00");
    }
    
    @Test
    @DisplayName("查詢 ACC002 帳戶餘額應回傳 120000.00")
    void testGetBalance_ACC002_Returns120000() {
        // Arrange
        String accountId = "ACC002";
        BigDecimal expectedBalance = new BigDecimal("120000.00");
        
        // Act
        BigDecimal actualBalance = accountService.getBalance(accountId);
        
        // Assert
        assertEquals(expectedBalance, actualBalance, "ACC002 餘額應為 120000.00");
    }
    
    @Test
    @DisplayName("查詢 ACC003 帳戶餘額應回傳 8500.50")
    void testGetBalance_ACC003_Returns8500Point50() {
        // Arrange
        String accountId = "ACC003";
        BigDecimal expectedBalance = new BigDecimal("8500.50");
        
        // Act
        BigDecimal actualBalance = accountService.getBalance(accountId);
        
        // Assert
        assertEquals(expectedBalance, actualBalance, "ACC003 餘額應為 8500.50");
    }
    
    @Test
    @DisplayName("查詢不存在的帳戶應拋出 AccountNotFoundException")
    void testGetBalance_InvalidAccount_ThrowsAccountNotFoundException() {
        // Arrange
        String invalidAccountId = "ACC999";
        
        // Act & Assert
        AccountNotFoundException exception = assertThrows(
            AccountNotFoundException.class,
            () -> accountService.getBalance(invalidAccountId),
            "查詢不存在的帳戶應拋出 AccountNotFoundException"
        );
        
        assertEquals(invalidAccountId, exception.getAccountId());
        assertTrue(exception.getMessage().contains("帳戶不存在"));
    }
    
    @Test
    @DisplayName("查詢空字串帳戶應拋出 AccountNotFoundException")
    void testGetBalance_EmptyAccountId_ThrowsException() {
        // Act & Assert
        assertThrows(
            AccountNotFoundException.class,
            () -> accountService.getBalance(""),
            "空字串帳戶應拋出例外"
        );
    }
    
    @Test
    @DisplayName("檢查 ACC001 帳戶存在應回傳 true")
    void testAccountExists_ACC001_ReturnsTrue() {
        // Act
        boolean exists = accountService.accountExists("ACC001");
        
        // Assert
        assertTrue(exists, "ACC001 帳戶應該存在");
    }
    
    @Test
    @DisplayName("檢查 ACC002 帳戶存在應回傳 true")
    void testAccountExists_ACC002_ReturnsTrue() {
        // Act
        boolean exists = accountService.accountExists("ACC002");
        
        // Assert
        assertTrue(exists, "ACC002 帳戶應該存在");
    }
    
    @Test
    @DisplayName("檢查 ACC003 帳戶存在應回傳 true")
    void testAccountExists_ACC003_ReturnsTrue() {
        // Act
        boolean exists = accountService.accountExists("ACC003");
        
        // Assert
        assertTrue(exists, "ACC003 帳戶應該存在");
    }
    
    @Test
    @DisplayName("檢查不存在的帳戶應回傳 false")
    void testAccountExists_InvalidAccount_ReturnsFalse() {
        // Act
        boolean exists = accountService.accountExists("ACC999");
        
        // Assert
        assertFalse(exists, "不存在的帳戶應回傳 false");
    }
    
    @Test
    @DisplayName("檢查空字串帳戶應回傳 false")
    void testAccountExists_EmptyAccountId_ReturnsFalse() {
        // Act
        boolean exists = accountService.accountExists("");
        
        // Assert
        assertFalse(exists, "空字串帳戶應回傳 false");
    }
    
    @Test
    @DisplayName("檢查 null 帳戶應回傳 false")
    void testAccountExists_NullAccountId_ReturnsFalse() {
        // Act
        boolean exists = accountService.accountExists(null);
        
        // Assert
        assertFalse(exists, "null 帳戶應回傳 false");
    }
    
    @Test
    @DisplayName("查詢 ACC001 交易記錄應回傳 3 筆記錄")
    void testGetRecentTransactions_ACC001_ReturnsThreeTransactions() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // Assert
        assertNotNull(transactions, "交易記錄不應為 null");
        assertEquals(3, transactions.size(), "應回傳 3 筆交易記錄");
    }
    
    @Test
    @DisplayName("交易記錄應按日期降序排列（最新在前）")
    void testGetRecentTransactions_OrderedByDateDescending() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // Assert
        assertTrue(
            transactions.get(0).getDate().isAfter(transactions.get(1).getDate()),
            "第一筆交易應比第二筆新"
        );
        assertTrue(
            transactions.get(1).getDate().isAfter(transactions.get(2).getDate()),
            "第二筆交易應比第三筆新"
        );
    }
    
    @Test
    @DisplayName("第一筆交易應為 ATM 提款 -500")
    void testGetRecentTransactions_FirstTransaction_IsATMWithdrawal() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        Transaction firstTransaction = transactions.get(0);
        
        // Assert
        assertEquals(new BigDecimal("-500"), firstTransaction.getAmount());
        assertEquals("ATM 提款", firstTransaction.getDescription());
        assertNotNull(firstTransaction.getDate());
        assertNotNull(firstTransaction.getBalance());
    }
    
    @Test
    @DisplayName("第二筆交易應為薪資入帳 3000")
    void testGetRecentTransactions_SecondTransaction_IsSalaryDeposit() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        Transaction secondTransaction = transactions.get(1);
        
        // Assert
        assertEquals(new BigDecimal("3000"), secondTransaction.getAmount());
        assertEquals("薪資入帳", secondTransaction.getDescription());
        assertNotNull(secondTransaction.getDate());
        assertNotNull(secondTransaction.getBalance());
    }
    
    @Test
    @DisplayName("第三筆交易應為信用卡繳費 -1200")
    void testGetRecentTransactions_ThirdTransaction_IsCreditCardPayment() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        Transaction thirdTransaction = transactions.get(2);
        
        // Assert
        assertEquals(new BigDecimal("-1200"), thirdTransaction.getAmount());
        assertEquals("信用卡繳費", thirdTransaction.getDescription());
        assertNotNull(thirdTransaction.getDate());
        assertNotNull(thirdTransaction.getBalance());
    }
    
    @Test
    @DisplayName("所有交易記錄都應有有效的日期")
    void testGetRecentTransactions_AllTransactionsHaveValidDates() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // Assert
        transactions.forEach(transaction -> {
            assertNotNull(transaction.getDate(), "交易日期不應為 null");
        });
    }
    
    @Test
    @DisplayName("所有交易記錄都應有有效的餘額")
    void testGetRecentTransactions_AllTransactionsHaveValidBalances() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // Assert
        transactions.forEach(transaction -> {
            assertNotNull(transaction.getBalance(), "交易餘額不應為 null");
            assertTrue(
                transaction.getBalance().compareTo(BigDecimal.ZERO) >= 0,
                "交易餘額應大於或等於 0"
            );
        });
    }
    
    @Test
    @DisplayName("所有交易記錄都應有描述")
    void testGetRecentTransactions_AllTransactionsHaveDescriptions() {
        // Act
        List<Transaction> transactions = accountService.getRecentTransactions("ACC001");
        
        // Assert
        transactions.forEach(transaction -> {
            assertNotNull(transaction.getDescription(), "交易描述不應為 null");
            assertFalse(transaction.getDescription().isEmpty(), "交易描述不應為空字串");
        });
    }
    
    @Test
    @DisplayName("查詢不存在帳戶的交易記錄應拋出例外")
    void testGetRecentTransactions_InvalidAccount_ThrowsException() {
        // Arrange
        String invalidAccountId = "ACC999";
        
        // Act & Assert
        AccountNotFoundException exception = assertThrows(
            AccountNotFoundException.class,
            () -> accountService.getRecentTransactions(invalidAccountId),
            "查詢不存在帳戶的交易記錄應拋出 AccountNotFoundException"
        );
        
        assertEquals(invalidAccountId, exception.getAccountId());
    }
    
    @Test
    @DisplayName("不同帳戶的交易記錄應該獨立")
    void testGetRecentTransactions_DifferentAccounts_IndependentTransactions() {
        // Act
        List<Transaction> transactions1 = accountService.getRecentTransactions("ACC001");
        List<Transaction> transactions2 = accountService.getRecentTransactions("ACC002");
        
        // Assert
        assertNotNull(transactions1);
        assertNotNull(transactions2);
        assertEquals(3, transactions1.size());
        assertEquals(3, transactions2.size());
        // 交易記錄應該是獨立的實例
        assertNotSame(transactions1, transactions2);
    }
    
    @Test
    @DisplayName("多次查詢同一帳戶應回傳一致的餘額")
    void testGetBalance_MultipleQueries_ConsistentResults() {
        // Act
        BigDecimal balance1 = accountService.getBalance("ACC001");
        BigDecimal balance2 = accountService.getBalance("ACC001");
        BigDecimal balance3 = accountService.getBalance("ACC001");
        
        // Assert
        assertEquals(balance1, balance2, "多次查詢應回傳相同餘額");
        assertEquals(balance2, balance3, "多次查詢應回傳相同餘額");
    }
}
