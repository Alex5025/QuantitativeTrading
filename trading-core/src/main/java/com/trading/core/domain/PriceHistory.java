package com.trading.core.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 歷史價格實體
 */
@Entity
@Table(name = "price_history", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "stock_id", "price_date" })
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class PriceHistory {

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
     * 價格日期
     */
    @Column(nullable = false)
    private LocalDate priceDate;

    /**
     * 開盤價
     */
    @Column(precision = 15, scale = 4)
    private BigDecimal openPrice;

    /**
     * 最高價
     */
    @Column(precision = 15, scale = 4)
    private BigDecimal highPrice;

    /**
     * 最低價
     */
    @Column(precision = 15, scale = 4)
    private BigDecimal lowPrice;

    /**
     * 收盤價
     */
    @Column(precision = 15, scale = 4)
    private BigDecimal closePrice;

    /**
     * 成交量
     */
    private Long volume;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
