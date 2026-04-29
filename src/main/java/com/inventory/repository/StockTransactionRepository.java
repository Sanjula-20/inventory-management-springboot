package com.inventory.repository;

import com.inventory.transaction.StockTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockTransactionRepository extends JpaRepository<StockTransaction, Long> {

    // Filter by type IN or OUT
    List<StockTransaction> findByType(String type);

    // Filter by product name
    List<StockTransaction> findByProductNameIgnoreCase(String productName);
}
