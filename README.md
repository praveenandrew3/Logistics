# 🚚 Logistics - Microservices Project

A Microservices-based Logistics Management System built with **Spring Boot** and **MySQL**.
Currently includes **Trade-Link Service** for managing Products, Inventory, Customers and Sales Orders.

## 🛠 Tech Stack

- **Java 21** - Programming Language
- **Spring Boot 3.x** - Backend Framework
- **Spring Data JPA / Hibernate** - ORM
- **MySQL** - Database
- **Maven** - Build Tool
- **Git & GitHub** - Version Control
- **IntelliJ IDEA** - IDE

## 📁 Project Structure
logistics/
├── trade-link-service/          # Main Microservice
│   ├── src/backend/java/com/logistics/trade_link_service/
│   │   ├── controller/          # REST Controllers
│   │   ├── service/             # Business Logic
│   │   ├── repository/          # JPA Repositories
│   │   ├── entity/              # JPA Entities
│   │   └── dto/                 # Request / Response DTOs
│   ├── src/backend/resources/
│   │   └── application.yaml     # App Config
│   └── pom.xml
└── database.sql                 # DB Schema

## ✨ Features - Trade-Link Service

### 📦 Product Module
- Create / Update / Delete / Get Products
- Product Search & Pagination

### 📊 Inventory Module
- Track Available Quantity
- Auto Stock Update on Order Create / Update / Delete

### 👤 Customer Module
- Customer CRUD

### 🧾 Sales Order Module
- Create Sales Order - Auto Reduces Stock
- Update Sales Order - Delta Logic (Only Difference Adjusted)
    - Ex: Order 20 -> Update to 200 = Stock Reduced by 180 Only
- Change Product in Update - Old Product Stock Returned, New Product Stock Reduced
- Delete Sales Order - Full Stock Returned Back
- Pagination with `Pageable`

## 🚀 How To Run

### 1. Clone Repo
```bash
git clone https://github.com/praveenandrew3/Logistics.git
cd Logistics

2. Setup Database
Create MySQL DatabaseImport database.sql OR Let JPA Auto-Create TablesUpdate DB Username / Password in application.yaml3. Run Servicebashcd trade-link-service
mvn spring-boot:runService will run on: http://localhost:8081

API Base URLjavascripthttp://localhost:8081/api/v1/...👨‍💻 Author
Praveen Andrew
GitHub: @praveenandrew3