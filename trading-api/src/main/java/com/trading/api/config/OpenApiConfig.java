package com.trading.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI 文件設定
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tradingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("量化交易系統 API")
                        .description("Spring Boot 量化交易平台 REST API 文件")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Trading System Team")
                                .email("support@trading.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("本地開發環境"),
                        new Server()
                                .url("https://api.trading.com")
                                .description("正式環境")));
    }
}
