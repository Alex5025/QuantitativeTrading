package com.trading.core.repository;

import com.trading.core.domain.Strategy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 交易策略資料存取介面
 */
@Repository
public interface StrategyRepository extends JpaRepository<Strategy, Long> {

    /**
     * 查詢所有啟用的策略
     */
    List<Strategy> findByIsActiveTrue();

    /**
     * 根據策略類型查詢
     */
    List<Strategy> findByStrategyType(Strategy.StrategyType strategyType);

    /**
     * 根據建立者查詢
     */
    List<Strategy> findByCreatedBy(String createdBy);
}
