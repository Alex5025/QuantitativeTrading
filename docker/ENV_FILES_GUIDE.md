# Docker Compose 環境變數載入說明

本專案使用兩個環境變數檔案：

## 1. .env - 應用程式設定
包含應用程式相關的環境變數：
- 資料庫連線資訊
- 訊息機器人憑證（LINE、Telegram、X/Twitter）
- Spring Boot 設定

## 2. .env.infra - 基礎設施設定
包含 Docker 容器資源限制與基礎設施設定：
- CPU 限制
- RAM 限制
- 網路設定
- 健康檢查設定
- 日誌設定

## 使用方式

### 方法 1：使用 --env-file 參數（推薦）

```bash
# 同時載入兩個環境變數檔案
docker-compose --env-file .env --env-file .env.infra up -d
```

### 方法 2：合併環境變數檔案

```bash
# Windows
copy .env + .env.infra .env.combined
docker-compose --env-file .env.combined up -d

# Linux/Mac
cat .env .env.infra > .env.combined
docker-compose --env-file .env.combined up -d
```

### 方法 3：在 docker-compose.yml 中指定

在 `docker-compose.yml` 頂部添加：
```yaml
env_file:
  - .env
  - .env.infra
```

## 資源限制說明

### CPU 限制
- `cpus: '2.0'` = 2 個 CPU 核心
- `cpus: '0.5'` = 0.5 個 CPU 核心

### Memory 限制
- `memory: 2G` = 2 GB
- `memory: 512M` = 512 MB

### Reservation vs Limit
- **Reservation**: 保證最小資源（軟限制）
- **Limit**: 最大可使用資源（硬限制）

## 調整建議

### 開發環境（當前設定）
- App: 2 CPU, 2G RAM
- PostgreSQL: 1 CPU, 1G RAM
- Redis: 0.5 CPU, 512M RAM
- RabbitMQ: 1 CPU, 1G RAM

### 測試環境
可降低 50%：
- App: 1 CPU, 1G RAM
- PostgreSQL: 0.5 CPU, 512M RAM
- Redis: 0.25 CPU, 256M RAM
- RabbitMQ: 0.5 CPU, 512M RAM

### 正式環境
根據實際負載監控後調整，建議：
- App: 4 CPU, 4G RAM
- PostgreSQL: 2 CPU, 4G RAM
- Redis: 1 CPU, 2G RAM
- RabbitMQ: 2 CPU, 2G RAM

## 監控資源使用

```bash
# 查看容器資源使用情況
docker stats

# 查看特定容器
docker stats trading-app trading-postgres trading-redis trading-rabbitmq
```
