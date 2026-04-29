# Inventory & Stock Management System
## Spring Boot + REST API + H2 Database + HTML/CSS Frontend

---

## ✅ How to Run in VS Code

### Prerequisites
- Java 17+ installed
- Maven installed (or use the Maven wrapper if added)
- VS Code with **Extension Pack for Java** installed

### Steps

1. **Open the folder** `inventory-springboot` in VS Code
2. Open the terminal: `Ctrl + \`` 
3. Run:
```bash
mvn spring-boot:run
```
4. Open your browser at: **http://localhost:8080**

---

## 🌐 REST API Endpoints (Postman)

| Option | Method | URL | Body |
|--------|--------|-----|------|
| 1 - Add Category | POST | `/api/categories` | `{"name":"Electronics"}` |
| 2 - Get Categories | GET | `/api/categories` | — |
| 3 - Add Product | POST | `/api/products` | `{"name":"Laptop","category":"Electronics","price":50000,"quantity":10}` |
| 4 - Get Products | GET | `/api/products` | — |
| 5 - Purchase Stock | POST | `/api/products/{id}/purchase` | `{"quantity":5}` |
| 6 - Sell Product | POST | `/api/products/{id}/sell` | `{"quantity":2}` |
| 7 - View Transactions | GET | `/api/transactions` | — |
| 8 - Search Product | GET | `/api/products/search?name=Laptop` | — |
| 9 - Update Price | PUT | `/api/products/{id}/price` | `{"price":45000}` |
| 10 - Deactivate | PUT | `/api/products/{id}/deactivate` | — |
| 11 - Low Stock | GET | `/api/products/low-stock` | — |
| 12 - Inventory Value | GET | `/api/inventory/value` | — |

---

## 🗄️ H2 Database Console

Access at: **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:inventorydb`
- Username: `sa`
- Password: *(leave blank)*

---

## 📦 Project Structure

```
inventory-springboot/
├── pom.xml
└── src/main/
    ├── java/com/inventory/
    │   ├── InventoryApplication.java
    │   ├── model/
    │   │   ├── Category.java
    │   │   ├── Customer.java
    │   │   ├── Supplier.java
    │   │   ├── Product.java
    │   │   └── Inventory.java
    │   ├── transaction/
    │   │   ├── Order.java (abstract)
    │   │   ├── PurchaseOrder.java
    │   │   ├── PurchaseOrderDetails.java
    │   │   ├── Sales.java
    │   │   ├── SalesDetails.java
    │   │   └── StockTransaction.java
    │   ├── user/
    │   │   └── User.java
    │   ├── repository/          ← JPA Repositories
    │   ├── service/
    │   │   └── InventoryService.java   ← All business logic
    │   └── controller/
    │       ├── ProductController.java  ← REST API
    │       └── WebController.java      ← HTML page
    └── resources/
        ├── application.properties
        ├── templates/
        │   └── index.html        ← Frontend UI
        └── static/
            ├── css/style.css
            └── js/app.js
```
