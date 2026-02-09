package com.trading.core.repository;

import com.trading.core.domain.Trade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 交易紀錄資料存取介面
 */
@Repository
public interface TradeRepository extends JpaRepository<Trade, Long> {

    /**
     * 根據使用者 ID 查詢交易紀錄
     */
    List<Trade> findByUserIdOrderByCreatedAtDesc(String userId);

    /**
     * 根據使用者 ID 和狀態查詢交易紀錄
     */
    List<Trade> findByUserIdAndStatus(String userId, Trade.TradeStatus status);

    /**
     * 根據股票 ID 查詢交易紀錄
     */
    List<Trade> findByStockId(Long stockId);
}
