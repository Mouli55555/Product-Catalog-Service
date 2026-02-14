# 🛒 Product Catalog Service

> An enterprise-level REST API service for managing products and categories with MySQL persistence and Docker deployment.

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED.svg)](https://www.docker.com/)

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
    - [Prerequisites](#prerequisites)
    - [Running Locally](#running-locally-without-docker)
    - [Running with Docker](#running-with-docker-recommended)
- [API Documentation](#-api-documentation)
- [API Endpoints](#-api-endpoints)
- [Testing](#-testing)
- [Author](#-author)

---

## 🎯 Overview

A robust backend REST API service built with **Java Spring Boot** that provides comprehensive product and category management capabilities. The service implements a many-to-many relationship between products and categories, supports full CRUD operations, and includes enterprise-grade features like validation, exception handling, and API documentation.

**Key Capabilities:**
- ✨ Category Management (CRUD)
- 📦 Product Management (CRUD)
- 🔗 Many-to-Many Product-Category Relationships
- 📝 Interactive Swagger API Documentation
- 🐳 Docker-based Deployment
- ⚡ MySQL Database Persistence

---

## 🚀 Features

### Category Management
- ✅ Create new categories
- ✅ Retrieve all categories
- ✅ Get category by ID
- ✅ Update existing categories
- ✅ Delete categories

### Product Management
- ✅ Create products with multiple categories
- ✅ Retrieve all products
- ✅ Get product by ID
- ✅ Update product details
- ✅ Delete products

### Additional Features
- 🔄 **Many-to-Many Relationship**: Products can belong to multiple categories
- ✔️ **Input Validation**: Comprehensive request validation
- 🛡️ **Exception Handling**: Proper error messages for invalid requests
- 🚫 **Duplicate Prevention**: Handles duplicate category/product scenarios
- 📖 **Swagger UI**: Interactive API documentation and testing
- 🐋 **Docker Support**: One-command deployment using `docker-compose`

---

## 🛠 Tech Stack

| Component           | Technology                        |
|---------------------|-----------------------------------|
| **Language**        | Java 17                           |
| **Framework**       | Spring Boot 3.x                   |
| **Database**        | MySQL 8.0                         |
| **ORM**             | Spring Data JPA + Hibernate       |
| **API Documentation** | Springdoc OpenAPI (Swagger)     |
| **Build Tool**      | Maven                             |
| **Containerization** | Docker + Docker Compose          |

---

## 📂 Project Structure

```
product-catalog-service/
│
├── src/
│   ├── main/
│   │   ├── java/com/catalog/productcatalog/
│   │   │   ├── controller/          # REST API Controllers
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── entity/              # JPA Entities
│   │   │   ├── repository/          # Database Repositories
│   │   │   ├── service/             # Service Interfaces
│   │   │   ├── service/impl/        # Service Implementations
│   │   │   └── exception/           # Custom Exception Handlers
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/                        # Unit and Integration Tests
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

Ensure you have the following installed:

- **Java 17** or higher
- **Maven 3.8+**
- **MySQL 8.0** (for local development)
- **Docker & Docker Compose** (for containerized deployment)

---

### Running Locally (Without Docker)

#### Step 1: Set Up MySQL Database

Create the required database:

```sql
CREATE DATABASE product_catalog_db;
```

#### Step 2: Configure Application Properties

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/product_catalog_db
spring.datasource.username=root
spring.datasource.password=root_password
```

#### Step 3: Run the Application

```bash
./mvnw spring-boot:run
```

The server will start at: **http://localhost:8081**

---

### Running with Docker (Recommended)

#### Step 1: Build the JAR File

```bash
./mvnw clean package -DskipTests
```

#### Step 2: Start Docker Containers

```bash
docker-compose up --build -d
```

#### Step 3: Verify Containers

```bash
docker ps
```

You should see two running containers:
- `product_catalog_mysql`
- `product_catalog_app`

---

## 📘 API Documentation

Once the application is running, access the interactive Swagger UI at:

**🔗 http://localhost:8081/swagger-ui.html**

The Swagger interface allows you to:
- Explore all available endpoints
- Test API requests directly from the browser
- View request/response schemas

---

## 📌 API Endpoints

### 📂 Category APIs

| Method | Endpoint                  | Description              |
|--------|---------------------------|--------------------------|
| POST   | `/api/categories`         | Create a new category    |
| GET    | `/api/categories`         | Get all categories       |
| GET    | `/api/categories/{id}`    | Get category by ID       |
| PUT    | `/api/categories/{id}`    | Update category          |
| DELETE | `/api/categories/{id}`    | Delete category          |

#### Example: Create Category

**Request:**
```http
POST /api/categories
Content-Type: application/json

{
  "name": "Electronics",
  "description": "Devices and gadgets"
}
```

---

### 📦 Product APIs

| Method | Endpoint                | Description            |
|--------|-------------------------|------------------------|
| POST   | `/api/products`         | Create a new product   |
| GET    | `/api/products`         | Get all products       |
| GET    | `/api/products/{id}`    | Get product by ID      |
| PUT    | `/api/products/{id}`    | Update product         |
| DELETE | `/api/products/{id}`    | Delete product         |

#### Example: Create Product

**Request:**
```http
POST /api/products
Content-Type: application/json

{
  "name": "iPhone 15",
  "sku": "APL-IP15",
  "description": "Apple Mobile Phone",
  "price": 120000,
  "categoryIds": [
    "UUID_OF_CATEGORY"
  ]
}
```

---

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```

This will execute all unit and integration tests to ensure the application works as expected.

---

## ✅ Submission Checklist

- ✔️ Spring Boot REST API implemented
- ✔️ MySQL database integration complete
- ✔️ Swagger UI documentation working
- ✔️ Exception handling implemented
- ✔️ Docker Compose setup complete
- ✔️ README documentation finalized
- ✔️ All CRUD operations tested

---

## 👨‍💻 Author

**Developed by Mouli**  
*Spring Boot Product Catalog Service - Mouli Project Submission*

---

## 📝 License

This project is created for educational purposes as part of a project submission.

---

<div align="center">

**⭐ If you found this project helpful, please give it a star!**

</div>