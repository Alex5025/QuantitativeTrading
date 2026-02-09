# 多階段建置 Dockerfile

# Stage 1: 建置階段
FROM maven:3.9-eclipse-temurin-17-alpine AS builder

WORKDIR /app

# 複製 POM 檔案並下載相依套件（利用 Docker 快取）
COPY pom.xml .
COPY trading-core/pom.xml trading-core/
COPY trading-api/pom.xml trading-api/
COPY trading-messaging/pom.xml trading-messaging/
COPY trading-app/pom.xml trading-app/

RUN mvn dependency:go-offline -B

# 複製原始碼並建置
COPY trading-core/src trading-core/src
COPY trading-api/src trading-api/src
COPY trading-messaging/src trading-messaging/src
COPY trading-app/src trading-app/src

RUN mvn clean package -DskipTests -B

# Stage 2: 執行階段
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# 建立非 root 使用者
RUN addgroup -S trading && adduser -S trading -G trading

# 從建置階段複製 JAR 檔案
COPY --from=builder /app/trading-app/target/*.jar app.jar

# 變更擁有者
RUN chown -R trading:trading /app

# 切換到非 root 使用者
USER trading

# 健康檢查
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

# 暴露埠號
EXPOSE 8080

# JVM 參數優化
ENV JAVA_OPTS="-Xms256m -Xmx512m -XX:+UseG1GC -XX:MaxGCPauseMillis=200"

# 啟動應用程式
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
