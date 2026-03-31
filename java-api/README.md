# 凱基銀行帳戶查詢 API - Java Spring Boot 版本

## 📋 專案概述

這是凱基銀行帳戶查詢 API 的 Java Spring Boot 實作版本，從原有的 .NET Core API 遷移而來。提供帳戶餘額查詢和交易記錄查詢功能。

**版本**: 1.0.0  
**框架**: Spring Boot 3.2.3  
**Java 版本**: 17  
**建置工具**: Maven

---

## 🏗️ 專案結構

```
java-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── kgibank/
│   │   │           └── account/
│   │   │               ├── AccountApplication.java          # Spring Boot 主程式
│   │   │               ├── controller/
│   │   │               │   └── AccountController.java       # REST 控制器
│   │   │               ├── service/
│   │   │               │   └── AccountService.java          # 業務邏輯
│   │   │               ├── model/
│   │   │               │   ├── Transaction.java             # 交易資料模型
│   │   │               │   ├── BalanceResponse.java         # 餘額回應 DTO
│   │   │               │   └── ErrorResponse.java           # 錯誤回應 DTO
│   │   │               └── exception/
│   │   │                   ├── AccountNotFoundException.java
│   │   │                   └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.yml                              # 應用程式配置
│   └── test/
│       └── java/
│           └── com/
│               └── kgibank/
│                   └── account/
│                       ├── controller/
│                       │   └── AccountControllerTest.java   # Controller 測試
│                       └── service/
│                           └── AccountServiceTest.java      # Service 測試
├── pom.xml                                                  # Maven 配置
└── README.md
```

---

## 🚀 快速開始

### 前置需求

- Java 17 或更高版本
- Maven 3.6 或更高版本

### 建置專案

```bash
cd java-api
mvn clean install
```

### 執行應用程式

```bash
mvn spring-boot:run
```

或者使用編譯後的 JAR 檔案：

```bash
java -jar target/account-api-1.0.0.jar
```

應用程式啟動後，會顯示以下訊息：

```
========================================
凱基銀行帳戶查詢 API (Java Spring Boot) 已啟動
API 端點：http://localhost:8080
測試：curl http://localhost:8080/api/account/ACC001/balance
========================================
```

---

## 📡 API 端點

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

**測試範例**:
```bash
# 查詢 ACC001 帳戶餘額
curl http://localhost:8080/api/account/ACC001/balance

# 查詢 ACC002 帳戶餘額
curl http://localhost:8080/api/account/ACC002/balance

# 查詢 ACC003 帳戶餘額
curl http://localhost:8080/api/account/ACC003/balance

# 查詢不存在的帳戶（會回傳 404）
curl http://localhost:8080/api/account/ACC999/balance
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
    "date": "2026-03-30T08:46:01",
    "amount": -500,
    "description": "ATM 提款",
    "balance": 50000.00
  },
  {
    "date": "2026-03-29T08:46:01",
    "amount": 3000,
    "description": "薪資入帳",
    "balance": 50500.00
  },
  {
    "date": "2026-03-26T08:46:01",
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

**測試範例**:
```bash
# 查詢 ACC001 交易記錄
curl http://localhost:8080/api/account/ACC001/transactions

# 查詢 ACC002 交易記錄
curl http://localhost:8080/api/account/ACC002/transactions

# 查詢不存在的帳戶（會回傳 404）
curl http://localhost:8080/api/account/ACC999/transactions
```

---

## 🧪 執行測試

### 執行所有測試

```bash
mvn test
```

### 執行特定測試類別

```bash
# 執行 Service 層測試
mvn test -Dtest=AccountServiceTest

# 執行 Controller 層測試
mvn test -Dtest=AccountControllerTest
```

### 測試覆蓋率報告

```bash
mvn clean test jacoco:report
```

報告會產生在 `target/site/jacoco/index.html`

---

## 💾 測試帳戶資料

系統預設提供以下測試帳戶：

| 帳戶編號 | 帳戶名稱 | 餘額 (TWD) |
|---------|---------|-----------|
| ACC001  | 張先生   | 50,000.00 |
| ACC002  | 李小姐   | 120,000.00 |
| ACC003  | 王先生   | 8,500.50 |

---

## 🛠️ 技術堆疊

- **框架**: Spring Boot 3.2.3
- **Java 版本**: 17
- **建置工具**: Maven
- **依賴管理**: Spring Boot Starter Parent
- **主要依賴**:
  - Spring Boot Starter Web
  - Lombok
  - Spring Boot DevTools
  - Spring Boot Starter Test

---

## 📝 架構設計

### 三層架構

1. **Controller 層** (`controller/`)
   - 處理 HTTP 請求和回應
   - 路由映射和參數驗證
   - 使用 `@RestController` 和 `@RequestMapping`

2. **Service 層** (`service/`)
   - 業務邏輯處理
   - 資料存取和處理
   - 使用 `@Service` 註解

3. **Model 層** (`model/`)
   - 資料傳輸物件 (DTO)
   - 領域模型
   - 使用 Lombok 減少樣板程式碼

### 例外處理

- **自訂例外**: `AccountNotFoundException`
- **全域處理器**: `GlobalExceptionHandler` 使用 `@RestControllerAdvice`
- 統一的錯誤回應格式

---

## 🔧 配置說明

### application.yml

```yaml
server:
  port: 8080                    # 應用程式監聽埠號

spring:
  application:
    name: kgi-bank-account-api  # 應用程式名稱

logging:
  level:
    com.kgibank: INFO           # 應用程式日誌層級
    org.springframework.web: INFO
```

### CORS 配置

目前設定為允許所有來源 (`@CrossOrigin(origins = "*")`)，適用於開發環境。

**生產環境建議**:
```java
@CrossOrigin(origins = "https://your-frontend-domain.com")
```

---

## 🔒 安全性考量

1. **輸入驗證**: 目前僅驗證帳戶是否存在
2. **錯誤訊息**: 避免洩漏敏感資訊
3. **CORS**: 生產環境應限制允許的來源
4. **日誌**: 記錄 API 存取和錯誤（使用 SLF4J）

---

## 📊 與 .NET Core 版本的對應

| 功能 | .NET Core | Java Spring Boot |
|------|-----------|------------------|
| Web 框架 | ASP.NET Core | Spring Boot 3.x |
| 控制器註解 | `[ApiController]` | `@RestController` |
| 路由映射 | `[Route]` | `@RequestMapping` |
| GET 方法 | `[HttpGet]` | `@GetMapping` |
| 回應類型 | `IActionResult` | `ResponseEntity<T>` |
| 數值類型 | `decimal` | `BigDecimal` |
| 日期時間 | `DateTime` | `LocalDateTime` |
| 依賴注入 | `AddSingleton` | `@Service` |
| CORS | `UseCors` | `@CrossOrigin` |

---

## 🐛 疑難排解

### 問題 1: Port 8080 已被佔用

**解決方案**: 修改 `application.yml` 中的 `server.port` 設定

```yaml
server:
  port: 8081  # 改用其他埠號
```

### 問題 2: Java 版本不符

**錯誤訊息**: `Unsupported class file major version`

**解決方案**: 確認 Java 版本為 17 或更高

```bash
java -version
```

### 問題 3: Maven 建置失敗

**解決方案**: 清除 Maven 快取並重新建置

```bash
mvn clean
mvn install -U
```

---

## 📚 參考資源

- [Spring Boot 官方文件](https://spring.io/projects/spring-boot)
- [Spring Framework 參考指南](https://docs.spring.io/spring-framework/reference/)
- [Maven 官方文件](https://maven.apache.org/guides/)
- [專案遷移設計文件](../MIGRATION_DESIGN.md)

---

## 📄 授權

本專案為凱基銀行內部使用。

---

## 👥 聯絡資訊

如有問題或建議，請聯絡開發團隊。

---

**最後更新**: 2026-03-31  
**版本**: 1.0.0