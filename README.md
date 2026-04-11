# 🛒 Product Listing Backend (eCommerce)

## 🚀 Overview

This project is a backend service for an eCommerce product listing system.
It provides APIs to manage products, search products, and view product details.
A minimal frontend is included for testing the APIs.

---

## 🧰 Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL (Local) / Cloud MySQL (Railway)
* REST APIs
* Swagger (OpenAPI)
* HTML, CSS, JavaScript (Minimal Frontend)

---

## 📦 Features

### ✅ Product Management (Admin)

* Create Product
* Update Product
* Delete Product
* View Product List

### 🔍 Product Search

* Search by keyword
* Filter by category, price, rating
* Pagination support

### 📄 Product Details

* Name
* Description
* Price
* Category
* Rating
* Stock
* Availability
* Images

---

## 🧱 Project Structure

```
src/main/java/com/example/productservice
│
├── controller
├── service
├── repository
├── entity
├── dto
├── config
├── specification
└── exception
```

---

## 🔗 API Endpoints

### 📌 Product APIs

| Method | Endpoint                       | Description       |
| ------ | ------------------------------ | ----------------- |
| POST   | /api/products                  | Create product    |
| GET    | /api/products/{id}             | Get product by ID |
| PUT    | /api/products/{id}             | Update product    |
| DELETE | /api/products/{id}             | Delete product    |
| GET    | /api/products?q=keyword&page=1 | Search products   |

---

## 🧪 API Testing

Use Postman or Swagger UI:

```
/swagger-ui/index.html
```

---

## 🖥️ Minimal Frontend

### Pages:

* `index.html` → Product search page
* `product.html` → Product detail page

Access:

```
http://localhost:8080/index.html
```

---

## ⚙️ Configuration

### 🔹 Local (application-dev.properties)

```
spring.datasource.url=jdbc:mysql://localhost:3306/task_product
spring.datasource.username=root
spring.datasource.password=your_password
```

### 🔹 Production (Render)

Uses environment variables:

```
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
```

---

## 🌐 Deployment

* Backend deployed on Render
* Database hosted on Railway (MySQL)

---

## ▶️ Run Locally

```
mvn spring-boot:run
```

Or with profile:

```
-Dspring.profiles.active=dev
```

---

## 📌 Evaluation Highlights

* Clean architecture (Controller → Service → Repository)
* DTO-based design
* Pagination & filtering
* Swagger documentation
* Cloud deployment
* Environment-based configuration

---

## 👨‍💻 Author

Barath

---

## 💬 Note

This project was built as part of a backend developer technical assessment.

---

✨ "Do it with passion or not at all."
