# 凱基銀行帳戶查詢 API - .NET Core 轉 Java 遷移設計文件

## 📋 專案概述

**專案名稱**: 凱基銀行帳戶查詢 API 現代化遷移  
**目標**: 將現有 .NET Core API 轉換為 Java Spring Boot 應用程式  
**版本**: 1.0.0  
**建立日期**: 2026-03-31  
**相關 Issue**: [#1 將專案從.netcore 轉換為java 程式碼](https://github.com/avis17chen-cpu/modernization-demo/issues/1)

---

## 🔍 現有 .NET Core 架構分析

### 1. 專案結構
```
dotnet-api/
├── Account.API.csproj      # 專案配置檔
├── Program.cs              # 應用程式進入點
├── AccountController.cs    # REST API 控制器
└── AccountService.cs       # 業務邏輯服務
```

### 2. 核心功能

#### 2.1 API 端點
| 端點 | 方法 | 功能 | 回應格式 |
|------|------|------|----------|
| `/api/account/{accountId}/balance` | GET | 查詢帳戶餘額 | `{ accountId, balance, currency }` |
| `/api/account/{accountId}/transactions` | GET | 查詢交易記錄 | `Transaction[]` |

#### 2.2 資料模型

**Transaction 類別**:
```csharp
public class Transaction
{
    public DateTime Date { get; set; }
    public decimal Amount { get; set; }
    public string Description { get; set; }
    public decimal Balance { get; set; }
}
```

#### 2.3 測試帳戶資料
- `ACC001`: 張先生 - 餘額 50,000 TWD
- `ACC002`: 李小姐 - 餘額 120,000 TWD
- `ACC003`: 王先生 - 餘額 8,500.50 TWD

### 3. 技術特性
- **框架**: ASP.NET Core (Minimal API)
- **依賴注入**: 使用內建 DI 容器
- **CORS**: 允許所有來源（開發環境配置）
- **資料儲存**: 記憶體內靜態字典（模擬資料）
- **錯誤處理**: HTTP 404 for 不存在的帳戶

---

## 🎯 Java Spring Boot 轉換設計

### 1. 目標架構

```
java-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── kgibank/
│   │   │           └── account/
│   │   │               ├── AccountApplication.java      # Spring Boot 主程式
│   │   │               ├── controller/
│   │   │               │   └── AccountController.java   # REST 控制器
│   │   │               ├── service/
│   │   │               │   └── AccountService.java      # 業務邏輯
│   │   │               ├── model/
│   │   │               │   ├── Transaction.java         # 交易資料模型
│   │   │               │   ├── BalanceResponse.java     # 餘額回應 DTO
│   │   │               │   └── ErrorResponse.java       # 錯誤回應 DTO
│   │   │               └── exception/
│   │   │                   ├── AccountNotFoundException.java
│   │   │                   └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.yml                          # 應用程式配置
│   └── test/
│       └── java/
│           └── com/
│               └── kgibank/
│                   └── account/
│                       ├── controller/
│                       │   └── AccountControllerTest.java
│                       └── service/
│                           └── AccountServiceTest.java
├── pom.xml                                              # Maven 配置
└── README.md
```

### 2. 技術堆疊對應

| .NET Core | Java Spring Boot | 說明 |
|-----------|------------------|------|
| ASP.NET Core | Spring Boot 3.x | Web 框架 |
| `[ApiController]` | `@RestController` | REST 控制器註解 |
| `[Route]` | `@RequestMapping` | 路由映射 |
| `[HttpGet]` | `@GetMapping` | GET 方法映射 |
| `IActionResult` | `ResponseEntity<T>` | HTTP 回應封裝 |
| `decimal` | `BigDecimal` | 精確數值類型 |
| `DateTime` | `LocalDateTime` | 日期時間類型 |
| Dependency Injection | `@Autowired` / Constructor Injection | 依賴注入 |
| `AddSingleton` | `@Service` (Singleton by default) | 服務註冊 |

### 3. 核心類別設計

#### 3.1 AccountController.java
```java
@RestController
@RequestMapping("/api/account")
@CrossOrigin(origins = "*")
public class AccountController {
    
    private final AccountService accountService;
    
    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    
    @GetMapping("/{accountId}/balance")
    public ResponseEntity<?> getBalance(@PathVariable String accountId) {
        // 實作邏輯
    }
    
    @GetMapping("/{accountId}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountId) {
        // 實作邏輯
    }
}
```

#### 3.2 AccountService.java
```java
@Service
public class AccountService {
    
    private static final Map<String, BigDecimal> accounts = new HashMap<>();
    
    static {
        accounts.put("ACC001", new BigDecimal("50000.00"));
        accounts.put("ACC002", new BigDecimal("120000.00"));
        accounts.put("ACC003", new BigDecimal("8500.50"));
    }
    
    public BigDecimal getBalance(String accountId) {
        // 實作邏輯
    }
    
    public boolean accountExists(String accountId) {
        // 實作邏輯
    }
    
    public List<Transaction> getRecentTransactions(String accountId) {
        // 實作邏輯
    }
}
```

#### 3.3 Transaction.java
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    private LocalDateTime date;
    private BigDecimal amount;
    private String description;
    private BigDecimal balance;
}
```

#### 3.4 GlobalExceptionHandler.java
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAccountNotFound(AccountNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            "帳戶不存在",
            ex.getAccountId()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
```

---

## 📝 API 規格文件

### 1. 查詢帳戶餘額

**端點**: `GET /api/account/{accountId}/balance`

**路徑參數**:
- `accountId` (string, required): 帳戶編號

**成功回應** (200 OK):
```json
{
  "accountId": "ACC001",
  "balance": 50000.00,
  "currency": "TWD"
}
```

**錯誤回應** (404 Not Found):
```json
{
  "error": "帳戶不存在",
  "accountId": "ACC999"
}
```

**範例請求**:
```bash
curl http://localhost:8080/api/account/ACC001/balance
```

---

### 2. 查詢交易記錄

**端點**: `GET /api/account/{accountId}/transactions`

**路徑參數**:
- `accountId` (string, required): 帳戶編號

**成功回應** (200 OK):
```json
[
  {
    "date": "2026-03-30T08:36:21",
    "amount": -500,
    "description": "ATM 提款",
    "balance": 50000.00
  },
  {
    "date": "2026-03-29T08:36:21",
    "amount": 3000,
    "description": "薪資入帳",
    "balance": 50500.00
  },
  {
    "date": "2026-03-26T08:36:21",
    "amount": -1200,
    "description": "信用卡繳費",
    "balance": 47500.00
  }
]
```

**錯誤回應** (404 Not Found):
```json
{
  "error": "帳戶不存在",
  "accountId": "ACC999"
}
```

**範例請求**:
```bash
curl http://localhost:8080/api/account/ACC001/transactions
```

---

## ✅ 驗收標準 (Acceptance Criteria)

### 功能性需求

#### AC-1: API 端點功能完整性
- [ ] **AC-1.1**: 實作 `GET /api/account/{accountId}/balance` 端點
  - 輸入有效帳戶 ID (ACC001, ACC002, ACC003)，回傳正確餘額
  - 回應格式包含 `accountId`, `balance`, `currency` 三個欄位
  - `currency` 固定為 "TWD"

- [ ] **AC-1.2**: 實作 `GET /api/account/{accountId}/transactions` 端點
  - 輸入有效帳戶 ID，回傳該帳戶的交易記錄列表
  - 交易記錄按日期降序排列（最新在前）
  - 每筆交易包含 `date`, `amount`, `description`, `balance` 欄位

#### AC-2: 錯誤處理
- [ ] **AC-2.1**: 查詢不存在的帳戶時，回傳 HTTP 404 狀態碼
- [ ] **AC-2.2**: 錯誤回應包含 `error` 訊息和 `accountId`
- [ ] **AC-2.3**: 錯誤訊息使用繁體中文："帳戶不存在"

#### AC-3: 資料正確性
- [ ] **AC-3.1**: ACC001 帳戶餘額為 50,000.00 TWD
- [ ] **AC-3.2**: ACC002 帳戶餘額為 120,000.00 TWD
- [ ] **AC-3.3**: ACC003 帳戶餘額為 8,500.50 TWD
- [ ] **AC-3.4**: 每個帳戶回傳 3 筆模擬交易記錄
- [ ] **AC-3.5**: 金額使用 `BigDecimal` 確保精確度（小數點後兩位）

### 非功能性需求

#### AC-4: 程式碼品質
- [ ] **AC-4.1**: 遵循 Java 命名慣例（駝峰式命名）
- [ ] **AC-4.2**: 使用 Spring Boot 最佳實踐（依賴注入、分層架構）
- [ ] **AC-4.3**: 程式碼包含適當的註解（類別、方法層級）
- [ ] **AC-4.4**: 無編譯警告或錯誤

#### AC-5: 架構設計
- [ ] **AC-5.1**: 採用三層架構：Controller → Service → Model
- [ ] **AC-5.2**: 使用 DTO 模式處理 API 回應
- [ ] **AC-5.3**: 實作全域例外處理器 (`@RestControllerAdvice`)
- [ ] **AC-5.4**: 服務層使用 `@Service` 註解，預設為 Singleton

#### AC-6: 配置與部署
- [ ] **AC-6.1**: 應用程式預設監聽 port 8080
- [ ] **AC-6.2**: 啟用 CORS 支援（允許所有來源）
- [ ] **AC-6.3**: 使用 `application.yml` 管理配置
- [ ] **AC-6.4**: 提供 Maven `pom.xml` 配置檔
- [ ] **AC-6.5**: 包含 Spring Boot 3.x 相關依賴

#### AC-7: 測試
- [ ] **AC-7.1**: 提供單元測試（Service 層）
- [ ] **AC-7.2**: 提供整合測試（Controller 層）
- [ ] **AC-7.3**: 測試覆蓋率達 80% 以上
- [ ] **AC-7.4**: 所有測試通過

#### AC-8: 文件
- [ ] **AC-8.1**: 提供 README.md 說明如何建置和執行
- [ ] **AC-8.2**: 包含 API 測試範例（curl 指令）
- [ ] **AC-8.3**: 說明專案結構和技術選型

### 驗收測試案例

#### 測試案例 1: 查詢有效帳戶餘額
```bash
# 請求
curl http://localhost:8080/api/account/ACC001/balance

# 預期回應 (200 OK)
{
  "accountId": "ACC001",
  "balance": 50000.00,
  "currency": "TWD"
}
```

#### 測試案例 2: 查詢不存在的帳戶
```bash
# 請求
curl http://localhost:8080/api/account/ACC999/balance

# 預期回應 (404 Not Found)
{
  "error": "帳戶不存在",
  "accountId": "ACC999"
}
```

#### 測試案例 3: 查詢交易記錄
```bash
# 請求
curl http://localhost:8080/api/account/ACC001/transactions

# 預期回應 (200 OK)
# 回傳 3 筆交易記錄，按日期降序排列
# 每筆記錄包含 date, amount, description, balance
```

#### 測試案例 4: 應用程式啟動
```bash
# 執行
mvn spring-boot:run

# 預期輸出
凱基銀行帳戶查詢 API (Java Spring Boot) 已啟動
API 端點：http://localhost:8080
測試：curl http://localhost:8080/api/account/ACC001/balance
```

---

## 🚀 實作建議

### 1. 開發步驟

#### Phase 1: 專案初始化
1. 使用 Spring Initializr 建立專案
   - Group: `com.kgibank`
   - Artifact: `account-api`
   - Dependencies: Spring Web, Lombok, Spring Boot DevTools
2. 建立專案目錄結構
3. 配置 `pom.xml` 和 `application.yml`

#### Phase 2: 核心功能開發
1. 建立資料模型 (Model)
   - `Transaction.java`
   - `BalanceResponse.java`
   - `ErrorResponse.java`
2. 實作服務層 (Service)
   - `AccountService.java`
3. 實作控制器層 (Controller)
   - `AccountController.java`
4. 實作例外處理
   - `AccountNotFoundException.java`
   - `GlobalExceptionHandler.java`

#### Phase 3: 測試與驗證
1. 撰寫單元測試
2. 撰寫整合測試
3. 執行所有測試並確保通過
4. 手動測試 API 端點

#### Phase 4: 文件與交付
1. 更新 README.md
2. 驗證所有驗收標準
3. 程式碼審查
4. 提交 Pull Request

### 2. 技術注意事項

#### 2.1 數值精確度
- 使用 `BigDecimal` 處理金額，避免浮點數精度問題
- 初始化範例: `new BigDecimal("50000.00")`
- 運算時使用 `add()`, `subtract()` 等方法

#### 2.2 日期時間處理
- 使用 `LocalDateTime` 取代 `Date`
- 格式化: `DateTimeFormatter.ISO_LOCAL_DATE_TIME`
- 時區考量: 台灣使用 UTC+8

#### 2.3 依賴注入
- 優先使用建構子注入 (Constructor Injection)
- 避免使用欄位注入 (`@Autowired` on field)
- 範例:
```java
private final AccountService accountService;

@Autowired
public AccountController(AccountService accountService) {
    this.accountService = accountService;
}
```

#### 2.4 例外處理
- 使用自訂例外類別 (`AccountNotFoundException`)
- 透過 `@RestControllerAdvice` 統一處理
- 回傳適當的 HTTP 狀態碼

#### 2.5 CORS 配置
```java
@CrossOrigin(origins = "*")  // 開發環境
// 生產環境應限制特定來源
```

### 3. Maven 依賴建議

```xml
<dependencies>
    <!-- Spring Boot Starter Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Lombok (減少樣板程式碼) -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    
    <!-- Spring Boot Starter Test -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

### 4. 效能考量
- 靜態資料使用 `static final` 宣告
- 考慮使用 `@Cacheable` 快取查詢結果（未來擴展）
- 交易記錄產生邏輯可優化為預先計算

### 5. 安全性建議
- 輸入驗證: 檢查 `accountId` 格式
- 錯誤訊息: 避免洩漏敏感資訊
- CORS: 生產環境應限制允許的來源
- 日誌: 記錄 API 存取和錯誤（使用 SLF4J）

---

## 📊 遷移對照表

| 功能 | .NET Core 實作 | Java Spring Boot 實作 | 狀態 |
|------|----------------|------------------------|------|
| Web 框架 | ASP.NET Core | Spring Boot 3.x | ⏳ 待實作 |
| 控制器 | `AccountController.cs` | `AccountController.java` | ⏳ 待實作 |
| 服務層 | `AccountService.cs` | `AccountService.java` | ⏳ 待實作 |
| 資料模型 | `Transaction` class | `Transaction.java` | ⏳ 待實作 |
| 依賴注入 | `AddSingleton<AccountService>()` | `@Service` | ⏳ 待實作 |
| 路由 | `[Route("api/account")]` | `@RequestMapping("/api/account")` | ⏳ 待實作 |
| GET 方法 | `[HttpGet("{accountId}/balance")]` | `@GetMapping("/{accountId}/balance")` | ⏳ 待實作 |
| 回應類型 | `IActionResult` | `ResponseEntity<?>` | ⏳ 待實作 |
| 錯誤處理 | `NotFound(new { ... })` | `@RestControllerAdvice` | ⏳ 待實作 |
| CORS | `UseCors(...)` | `@CrossOrigin` | ⏳ 待實作 |
| 配置檔 | `appsettings.json` | `application.yml` | ⏳ 待實作 |
| 建置工具 | `.csproj` | `pom.xml` (Maven) | ⏳ 待實作 |
| 單元測試 | xUnit / NUnit | JUnit 5 | ⏳ 待實作 |

---

## 🔗 參考資源

### 官方文件
- [Spring Boot 官方文件](https://spring.io/projects/spring-boot)
- [Spring Framework 參考指南](https://docs.spring.io/spring-framework/reference/)
- [Maven 官方文件](https://maven.apache.org/guides/)

### 最佳實踐
- [Spring Boot Best Practices](https://www.baeldung.com/spring-boot-best-practices)
- [RESTful API Design Guidelines](https://restfulapi.net/)
- [Java Code Conventions](https://www.oracle.com/java/technologies/javase/codeconventions-contents.html)

### 工具
- [Spring Initializr](https://start.spring.io/)
- [Postman](https://www.postman.com/) - API 測試工具
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) - 推薦 IDE

---

## 📅 時程規劃

| 階段 | 工作項目 | 預估時間 | 負責人 |
|------|----------|----------|--------|
| Phase 1 | 專案初始化與環境設定 | 0.5 天 | 開發團隊 |
| Phase 2 | 核心功能開發 | 2 天 | 開發團隊 |
| Phase 3 | 測試與驗證 | 1 天 | QA 團隊 |
| Phase 4 | 文件與交付 | 0.5 天 | 開發團隊 |
| **總計** | | **4 天** | |

---

## ✨ 結論

本設計文件提供了將凱基銀行帳戶查詢 API 從 .NET Core 遷移至 Java Spring Boot 的完整藍圖。透過詳細的架構設計、明確的驗收標準，以及實作建議，開發團隊可以系統化地完成遷移工作，確保新系統在功能、效能、和程式碼品質上都達到預期標準。

**關鍵成功因素**:
1. 嚴格遵循驗收標準
2. 採用 Spring Boot 最佳實踐
3. 完整的測試覆蓋
4. 清晰的程式碼文件

---

**文件版本**: 1.0.0  
**最後更新**: 2026-03-31  
**維護者**: 開發團隊  
**審核者**: 技術主管
