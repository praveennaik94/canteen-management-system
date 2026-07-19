# 🍽️ Multi-Canteen Management System

> **Backend Engineering Project**  
> Spring Boot + MySQL + JWT + Docker + Optimized REST APIs

---

## 📌 Project Coverage

| Feature | Status |
|---|---|
| Spring Boot backend service | ✅ Done |
| MySQL database integration | ✅ Done |
| JWT Authentication & Authorization (built from scratch) | ✅ Done |
| Role-based access (Admin / Canteen / Student) | ✅ Done |
| Multi-canteen support | ✅ Done |
| Order management APIs | ✅ Done |
| Global exception handling | ✅ Done |
| JPQL query optimization | ✅ Done |
| Optimistic locking for concurrent orders | ✅ Done |
| DTO pattern for API contracts | ✅ Done |
| Dockerized deployment | ✅ Done |
| Unit testing (JUnit) | ✅ Done |

---

## 📖 Overview

The Multi-Canteen Management System is a **production-style backend platform** designed to manage food ordering across multiple college canteens. It supports distinct roles for Admins, Canteen staff, and Students, each with scoped access to relevant operations — from menu management to order placement and tracking.

The system was built with a strong focus on **performance and data consistency**, using optimized JPQL queries and optimistic locking to safely handle concurrent order requests without sacrificing speed.

---

## 🔄 System Workflow

```
User (Admin / Canteen / Student)
     │
     ▼
Spring Boot REST API  ──►  JWT Auth Filter  ──►  Role-based Access Check
     │
     ▼
Service Layer (business logic, DTO mapping)
     │
     ▼
MySQL Database (optimized JPQL, optimistic locking)
     │
     ▼
Response returned via REST API
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Backend Core** | Java, Spring Boot, Spring Data JPA, Hibernate |
| **Authentication** | JWT (built from scratch) |
| **Database** | MySQL |
| **API Documentation** | REST APIs (15+ endpoints) |
| **Testing** | JUnit |
| **Build Tool** | Maven |
| **Deployment** | Docker (image pushed to Docker Hub) |

---

## 📁 Project Structure

```
Multi-College-Canteen-Management-System/
├── src/main/java/
│   ├── controller/              # REST Controllers
│   ├── service/                 # Business logic
│   ├── repository/              # JPA Repositories (optimized JPQL)
│   ├── model/                   # Entities (User, Canteen, MenuItem, Order)
│   ├── dto/                     # Request/Response DTOs
│   ├── security/                # JWT filter, config
│   └── exception/                # Global exception handling (@ControllerAdvice)
│
├── src/test/java/                # JUnit test cases
├── Dockerfile
└── README.md
```

---

## ⚙️ Prerequisites

- Java 17+
- MySQL 8+
- Maven 3.8+
- Docker (optional, for containerized deployment)

---

## ▶️ Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/praveennaik94/Multi-College-Canteen-Management-System.git
cd Multi-College-Canteen-Management-System
```

---

### 2. Configure the Application

Edit `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/canteen_db
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password
spring.jpa.hibernate.ddl-auto=update

# JWT
jwt.secret=your_jwt_secret_key
jwt.expiration=86400000
```

---

### 3. Run the Application

```bash
mvn spring-boot:run
```

Backend runs at: **`http://localhost:8080`**

---

### 4. Run with Docker (Optional)

```bash
docker build -t multi-canteen-system .
docker run -p 8080:8080 multi-canteen-system
```

---

## 🗄️ Database Schema (High-Level)

### Users
| Column | Type | Notes |
|---|---|---|
| id | BIGINT (PK) | Auto-generated |
| name | VARCHAR | Full name |
| email | VARCHAR | Unique |
| password | VARCHAR | Hashed |
| role | ENUM | ADMIN / CANTEEN / STUDENT |

### Canteens
| Column | Type | Notes |
|---|---|---|
| id | BIGINT (PK) | Auto-generated |
| name | VARCHAR | |
| location | VARCHAR | |

### Orders
| Column | Type | Notes |
|---|---|---|
| id | BIGINT (PK) | Auto-generated |
| user_id | BIGINT (FK) | References users |
| canteen_id | BIGINT (FK) | References canteens |
| status | ENUM | PLACED / PREPARING / COMPLETED / CANCELLED |
| version | INT | Used for optimistic locking |
| created_at | TIMESTAMP | |

---

## 🔐 Security

- All APIs (except `/auth/**`) require a valid **JWT Bearer token**, implemented from scratch
- Role-based access control restricts endpoints by Admin / Canteen / Student role
- Global exception handling via `@ControllerAdvice`
- Optimistic locking prevents lost updates on concurrent order modifications

---

## ⚡ Performance Optimizations

- Reduced API response time by **~40%** through JPQL query tuning, indexing, and schema design
- Applied the **DTO pattern** to decouple internal JPA entities from external API contracts

---

## 🔮 Future Enhancements

- [ ] Menu recommendation engine
- [ ] Real-time order status updates
- [ ] Payment gateway integration

---

## 👨‍💻 Author

**Praveen Naik**  
GitHub: [@praveennaik94](https://github.com/praveennaik94)  
Email: naikp3256@gmail.com  
LinkedIn: [linkedin.com/in/praveen-naik](https://www.linkedin.com/in/islavath-praveen-naik/)
