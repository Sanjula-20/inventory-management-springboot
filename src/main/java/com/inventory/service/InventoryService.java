package com.inventory.service;

import com.inventory.model.*;
import com.inventory.repository.*;
import com.inventory.transaction.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final StockTransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;
    private final SupplierRepository supplierRepository;

    // currentUser mirrors the static field in original MainApp
    private static final String CURRENT_USER = "admin";

    // ID counter mirrors static idCounter in original Product class
    private int idCounter = 1;

    private synchronized String generateProductId() {
        // Find highest existing P-number to avoid collisions on restart
        List<Product> all = productRepository.findAll();
        int max = 0;
        for (Product p : all) {
            try {
                int num = Integer.parseInt(p.getProductId().substring(1));
                if (num > max) max = num;
            } catch (Exception ignored) {}
        }
        return "P" + (max + 1);
    }

    // ==================== CATEGORY OPERATIONS ====================

    // addCategory() - same as original
    public Category addCategory(String name) {
        Category category = new Category(name);
        return categoryRepository.save(category);
    }

    // displayCategories() - same as original
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // ==================== PRODUCT OPERATIONS ====================

    // addProduct() - same as original
    public Product addProduct(String name, String category, double price, int qty) {
        String productId = generateProductId();
        Product p = new Product(productId, name, category, price, qty, CURRENT_USER);
        return productRepository.save(p);
    }

    // displayProducts() - same as original
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // searchProduct() - same as original (case-insensitive name match)
    public List<Product> searchProductByName(String name) {
        return productRepository.findByNameIgnoreCase(name);
    }

    // getProductById for REST convenience
    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

    // updatePrice() - same as original
    public Product updatePrice(String productId, double newPrice) {
        Optional<Product> opt = productRepository.findById(productId);
        if (opt.isPresent()) {
            Product p = opt.get();
            p.updatePrice(newPrice, CURRENT_USER);
            return productRepository.save(p);
        }
        throw new RuntimeException("Product not found: " + productId);
    }

    // deactivateProduct() - same as original
    public Product deactivateProduct(String productId) {
        Optional<Product> opt = productRepository.findById(productId);
        if (opt.isPresent()) {
            Product p = opt.get();
            p.deactivate(CURRENT_USER);
            return productRepository.save(p);
        }
        throw new RuntimeException("Product not found: " + productId);
    }

    // ==================== STOCK OPERATIONS ====================

    // purchaseStock() - same logic as original
    public Product purchaseStock(String productId, int qty) {
        Optional<Product> opt = productRepository.findById(productId);
        if (opt.isPresent()) {
            Product p = opt.get();
            if (!p.getStatus().equals("ACTIVE")) {
                throw new RuntimeException("Product is inactive");
            }
            p.addStock(qty, CURRENT_USER);
            productRepository.save(p);
            // Log stock transaction — same as original
            transactionRepository.save(new StockTransaction("IN", p.getName(), qty));
            return p;
        }
        throw new RuntimeException("Product not found or inactive: " + productId);
    }

    // sellProduct() - same logic as original (includes insufficient stock check)
    public Product sellProduct(String productId, int qty) {
        Optional<Product> opt = productRepository.findById(productId);
        if (opt.isPresent()) {
            Product p = opt.get();
            if (!p.getStatus().equals("ACTIVE")) {
                throw new RuntimeException("Product is inactive");
            }
            if (p.getQuantity() < qty) {
                throw new RuntimeException("Insufficient stock. Available: " + p.getQuantity());
            }
            p.reduceStock(qty, CURRENT_USER);
            productRepository.save(p);
            // Log stock transaction — same as original
            transactionRepository.save(new StockTransaction("OUT", p.getName(), qty));
            return p;
        }
        throw new RuntimeException("Product not found or inactive: " + productId);
    }

    // viewTransactions() - same as original
    public List<StockTransaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // lowStockAlert() - same as original: qty < 5 AND status ACTIVE
    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThanAndStatus(5, "ACTIVE");
    }

    // inventoryValue() - same as original: sum(price * qty) for ACTIVE products
    public double getTotalInventoryValue() {
        List<Product> activeProducts = productRepository.findByStatus("ACTIVE");
        double total = 0;
        for (Product p : activeProducts) {
            total += p.getPrice() * p.getQuantity();
        }
        return total;
    }

    // ==================== CUSTOMER & SUPPLIER ====================

    public Customer addCustomer(String name) {
        return customerRepository.save(new Customer(name));
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Supplier addSupplier(String name) {
        return supplierRepository.save(new Supplier(name));
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }
}
