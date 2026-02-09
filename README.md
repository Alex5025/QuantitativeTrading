# 量化交易系統

Spring Boot 量化交易平台，支援多訊息平台整合（LINE、Telegram、X/Twitter）。

## 🚀 快速開始

### 前置需求

- Java 17+
- Maven 3.9+
- Docker & Docker Compose

### 本地開發環境啟動

1. **設定環境變數**

複製環境變數範本檔案：
```bash
cd docker
cp .env.sample .env
```

編輯 `.env` 檔案，填入您的訊息機器人憑證：
- LINE Bot: `LINE_CHANNEL_TOKEN`, `LINE_CHANNEL_SECRET`
- Telegram Bot: `TELEGRAM_BOT_TOKEN`, `TELEGRAM_BOT_USERNAME`
- X/Twitter: `TWITTER_API_KEY`, `TWITTER_API_SECRET`, `TWITTER_ACCESS_TOKEN`, `TWITTER_ACCESS_TOKEN_SECRET`

**（可選）調整基礎設施資源限制**：
- 編輯 `.env.infra` 調整 CPU、RAM 限制
- 預設設定適用於開發環境
- 詳見 `docker/ENV_FILES_GUIDE.md`

2. **啟動 Docker 服務**
```bash
docker-compose --env-file .env --env-file .env.infra up -d
```

這將啟動：
- PostgreSQL (5432)
- Redis (6379)
- RabbitMQ (5672, 管理介面: 15672)

3. **建置專案**
```bash
mvn clean install
```

4. **執行應用程式**
```bash
cd trading-app
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

應用程式將在 http://localhost:8080 啟動

## 📚 API 文件

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **OpenAPI YAML**: http://localhost:8080/v3/api-docs.yaml

## 🔧 管理介面

- **RabbitMQ 管理**: http://localhost:15672 (guest/guest)

## 🏗️ 專案結構

```
QuantitativeTrading/
├── trading-core/          # 核心業務邏輯
├── trading-api/           # REST API
├── trading-messaging/     # 訊息機器人整合
├── trading-app/           # 主應用程式
├── docker/                # Docker 設定
└── volumes/               # Docker volumes 資料目錄
    ├── postgres/          # PostgreSQL 資料
    ├── redis/             # Redis 資料
    └── rabbitmq/          # RabbitMQ 資料
```

**Docker 網路設定**：
- 網路名稱：`trading-network`
- 子網段：`172.28.0.0/16`
- 閘道：`172.28.0.1`
- 用途：避免與其他 Docker 專案網路衝突

**資料持久化**：
- 所有 Docker volumes 資料儲存在 `volumes/` 目錄
- 資料會保留在本地，即使容器刪除也不會遺失
- `.gitignore` 已設定忽略資料檔案，但保留目錄結構

## 🧪 測試

```bash
# 單元測試
mvn test

# 整合測試
mvn verify

# 程式碼品質檢查
mvn checkstyle:check
mvn spotless:check
```

## 📦 技術堆疊

- **後端**: Spring Boot 3.2, Java 17
- **資料庫**: PostgreSQL 15
- **快取**: Redis 7
- **訊息佇列**: RabbitMQ 3
- **資料庫遷移**: Liquibase
- **API 文件**: OpenAPI 3.0 (Springdoc)
- **訊息平台**: LINE Bot, Telegram Bot, X/Twitter

## 📝 授權

本專案採用 MIT 授權
