package com.trading.core.repository;

import com.trading.core.domain.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 歷史價格資料存取介面
 */
@Repository
public interface PriceHistoryRepository extends JpaRepository<PriceHistory, Long> {

    /**
     * 根據股票 ID 和日期查詢
     */
    Optional<PriceHistory> findByStockIdAndPriceDate(Long stockId, LocalDate priceDate);

    /**
     * 根據股票 ID 查詢指定日期範圍的價格
     */
    List<PriceHistory> findByStockIdAndPriceDateBetweenOrderByPriceDateAsc(
            Long stockId, LocalDate startDate, LocalDate endDate);

    /**
     * 根據股票 ID 查詢最近 N 天的價格
     */
    List<PriceHistory> findTop30ByStockIdOrderByPriceDateDesc(Long stockId);
}
