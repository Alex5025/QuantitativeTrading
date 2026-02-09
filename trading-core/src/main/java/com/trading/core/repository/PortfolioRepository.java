package com.trading.core.repository;

import com.trading.core.domain.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 投資組合資料存取介面
 */
@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    /**
     * 根據使用者 ID 查詢所有持股
     */
    List<Portfolio> findByUserId(String userId);

    /**
     * 根據使用者 ID 和股票 ID 查詢
     */
    Optional<Portfolio> findByUserIdAndStockId(String userId, Long stockId);

    /**
     * 檢查使用者是否持有某股票
     */
    boolean existsByUserIdAndStockId(String userId, Long stockId);
}
