package com.trading.core.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

/**
 * 投資組合持股實體
 */
@Entity
@Table(name = "portfolios", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "user_id", "stock_id" })
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 使用者 ID
     */
    @Column(nullable = false, length = 100)
    private String userId;

    /**
     * 關聯的股票
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id", nullable = false)
    private Stock stock;

    /**
     * 持有數量
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * 平均成本
     */
    @Column(nullable = false, precision = 15, scale = 4)
    private BigDecimal averageCost;

    /**
     * 總成本
     */
    @Column(nullable = false, precision = 15, scale = 4)
    private BigDecimal totalCost;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * 計算當前市值
     */
    public BigDecimal calculateCurrentValue() {
        if (stock != null && stock.getCurrentPrice() != null) {
            return stock.getCurrentPrice().multiply(BigDecimal.valueOf(quantity));
        }
        return BigDecimal.ZERO;
    }

    /**
     * 計算損益
     */
    public BigDecimal calculateProfitLoss() {
        return calculateCurrentValue().subtract(totalCost);
    }

    /**
     * 計算報酬率（百分比）
     */
    public BigDecimal calculateReturnRate() {
        if (totalCost.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return calculateProfitLoss()
                .divide(totalCost, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
    }
}
