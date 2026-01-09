# Order Management System

A backend Order Management System built using Spring Boot that manages customers, products, and orders with a clean RESTful architecture and relational database design.

This project demonstrates real-world backend engineering concepts such as CRUD operations, database relationships, layered architecture, and REST API development.

---

## 🚀 Features

- Create, update, and delete orders
- Manage customers and products
- Maintain one-to-many relationship between orders and products
- Track order status and order history
- RESTful APIs for all business operations

---

## 🧩 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- REST APIs
- MySQL
- Maven

---
## 🗃 Database Design

The system uses relational mapping between entities:

- One Order → Many Products
- One Customer → Many Orders

JPA and Hibernate are used for ORM and relationship handling.

---

## 🔌 API Overview

The application exposes REST endpoints for:

- Order creation and updates
- Customer management
- Product management
- Order status tracking

All APIs follow REST principles and return JSON responses.


