package com.inventory.controller;

import com.inventory.model.*;
import com.inventory.service.InventoryService;
import com.inventory.transaction.StockTransaction;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final InventoryService inventoryService;

    // ==================== CATEGORY ENDPOINTS ====================

    // Option 1: Add Category
    @PostMapping("/categories")
    public ResponseEntity<Category> addCategory(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(inventoryService.addCategory(name));
    }

    // Option 2: Display Categories
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(inventoryService.getAllCategories());
    }

    // ==================== PRODUCT ENDPOINTS ====================

    // Option 3: Add Product
    @PostMapping("/products")
    public ResponseEntity<?> addProduct(@RequestBody Map<String, Object> body) {
        try {
            String name = (String) body.get("name");
            String category = (String) body.get("category");
            double price = Double.parseDouble(body.get("price").toString());
            int qty = Integer.parseInt(body.get("quantity").toString());

            if (inventoryService.getAllCategories().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Add a category first"));
            }

            Product p = inventoryService.addProduct(name, category, price, qty);
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Option 4: Display Products
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(inventoryService.getAllProducts());
    }

    // Get product by ID
    @GetMapping("/products/{id}")
    public ResponseEntity<?> getProductById(@PathVariable String id) {
        return inventoryService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Option 5: Purchase Stock (Add stock IN)
    @PostMapping("/products/{id}/purchase")
    public ResponseEntity<?> purchaseStock(@PathVariable String id,
                                           @RequestBody Map<String, Integer> body) {
        try {
            int qty = body.get("quantity");
            Product p = inventoryService.purchaseStock(id, qty);
            return ResponseEntity.ok(Map.of(
                    "message", "Stock updated successfully",
                    "product", p
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Option 6: Sell Product (Stock OUT)
    @PostMapping("/products/{id}/sell")
    public ResponseEntity<?> sellProduct(@PathVariable String id,
                                         @RequestBody Map<String, Integer> body) {
        try {
            int qty = body.get("quantity");
            Product p = inventoryService.sellProduct(id, qty);
            return ResponseEntity.ok(Map.of(
                    "message", "Sale completed successfully",
                    "product", p
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Option 7: View Transactions
    @GetMapping("/transactions")
    public ResponseEntity<List<StockTransaction>> getTransactions() {
        return ResponseEntity.ok(inventoryService.getAllTransactions());
    }

    // Option 8: Search Product by name
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String name) {
        return ResponseEntity.ok(inventoryService.searchProductByName(name));
    }

    // Option 9: Update Product Price
    @PutMapping("/products/{id}/price")
    public ResponseEntity<?> updatePrice(@PathVariable String id,
                                         @RequestBody Map<String, Double> body) {
        try {
            double newPrice = body.get("price");
            Product p = inventoryService.updatePrice(id, newPrice);
            return ResponseEntity.ok(Map.of(
                    "message", "Price updated successfully",
                    "product", p
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Option 10: Deactivate Product
    @PutMapping("/products/{id}/deactivate")
    public ResponseEntity<?> deactivateProduct(@PathVariable String id) {
        try {
            Product p = inventoryService.deactivateProduct(id);
            return ResponseEntity.ok(Map.of(
                    "message", "Product set to INACTIVE",
                    "product", p
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Option 11: Low Stock Alert (qty < 5 AND ACTIVE)
    @GetMapping("/products/low-stock")
    public ResponseEntity<List<Product>> getLowStock() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }

    // Option 12: Total Inventory Value
    @GetMapping("/inventory/value")
    public ResponseEntity<Map<String, Double>> getInventoryValue() {
        double value = inventoryService.getTotalInventoryValue();
        return ResponseEntity.ok(Map.of("totalInventoryValue", value));
    }

    // ==================== CUSTOMER ENDPOINTS ====================

    @PostMapping("/customers")
    public ResponseEntity<Customer> addCustomer(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(inventoryService.addCustomer(body.get("name")));
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getCustomers() {
        return ResponseEntity.ok(inventoryService.getAllCustomers());
    }

    // ==================== SUPPLIER ENDPOINTS ====================

    @PostMapping("/suppliers")
    public ResponseEntity<Supplier> addSupplier(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(inventoryService.addSupplier(body.get("name")));
    }

    @GetMapping("/suppliers")
    public ResponseEntity<List<Supplier>> getSuppliers() {
        return ResponseEntity.ok(inventoryService.getAllSuppliers());
    }
}
