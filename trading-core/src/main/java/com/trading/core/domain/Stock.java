package com.trading.core.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 股票實體
 */
@Entity
@Table(name = "stocks")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 股票代碼（例如：2330, TSLA）
     */
    @Column(nullable = false, unique = true, length = 20)
    private String symbol;

    /**
     * 股票名稱
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * 交易所（例如：TWSE, NASDAQ）
     */
    @Column(length = 50)
    private String exchange;

    /**
     * 幣別
     */
    @Column(length = 10)
    @Builder.Default
    private String currency = "TWD";

    /**
     * 當前價格
     */
    @Column(precision = 15, scale = 4)
    private BigDecimal currentPrice;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
