package com.trading.core.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 交易執行紀錄實體
 */
@Entity
@Table(name = "trades")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 關聯的股票
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id", nullable = false)
    private Stock stock;

    /**
     * 使用者 ID
     */
    @Column(nullable = false, length = 100)
    private String userId;

    /**
     * 交易類型
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TradeType tradeType;

    /**
     * 數量
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * 價格
     */
    @Column(nullable = false, precision = 15, scale = 4)
    private BigDecimal price;

    /**
     * 總金額
     */
    @Column(nullable = false, precision = 15, scale = 4)
    private BigDecimal totalAmount;

    /**
     * 狀態
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    @Builder.Default
    private TradeStatus status = TradeStatus.PENDING;

    /**
     * 執行時間
     */
    private LocalDateTime executedAt;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * 交易類型枚舉
     */
    public enum TradeType {
        BUY, // 買入
        SELL // 賣出
    }

    /**
     * 交易狀態枚舉
     */
    public enum TradeStatus {
        PENDING, // 待處理
        EXECUTED, // 已執行
        CANCELLED, // 已取消
        FAILED // 失敗
    }
}
