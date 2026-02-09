package com.trading.core.repository;

import com.trading.core.domain.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 股票資料存取介面
 */
@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    /**
     * 根據股票代碼查詢
     */
    Optional<Stock> findBySymbol(String symbol);

    /**
     * 檢查股票代碼是否存在
     */
    boolean existsBySymbol(String symbol);
}
