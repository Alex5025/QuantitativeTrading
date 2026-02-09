package com.trading.core.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 交易策略實體
 */
@Entity
@Table(name = "strategies")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Strategy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 策略名稱
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * 策略描述
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * 策略類型
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private StrategyType strategyType;

    /**
     * 策略參數（JSON 格式）
     */
    @Column(columnDefinition = "TEXT")
    private String parameters;

    /**
     * 是否啟用
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    /**
     * 建立者
     */
    @Column(length = 100)
    private String createdBy;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * 策略類型枚舉
     */
    public enum StrategyType {
        MOMENTUM, // 動量策略
        MEAN_REVERSION, // 均值回歸
        BREAKOUT, // 突破策略
        GRID_TRADING, // 網格交易
        ARBITRAGE, // 套利策略
        CUSTOM // 自定義策略
    }
}
