package com.inventory.repository;

import com.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    // Search by name (case-insensitive) - same as original searchProduct()
    List<Product> findByNameIgnoreCase(String name);

    // Find all active products
    List<Product> findByStatus(String status);

    // Low stock alert - same as original lowStockAlert() where qty < 5 and ACTIVE
    List<Product> findByQuantityLessThanAndStatus(int quantity, String status);
}
