
---

# Task Manager - Backend (Spring Boot 3.4)

A robust and secure **RESTful API** built with **Java 21** and **Spring Boot 3.4**, designed to provide high-performance task management services with built-in security and monitoring.

---

## Technical Stack

* **Java 21:** Utilizing the latest LTS version for better performance and modern features.
* **Spring Security & JWT:** Secure, stateless authentication and authorization.
* **Spring Data JPA:** Efficient database communication and ORM using MySQL.
* **AOP (Aspect-Oriented Programming):** Custom `LoggingAspect` to monitor performance and execution time of service methods.
* **Validation (Jakarta Validation):** Robust server-side validation for all incoming data.
* **Global Exception Handling:** A centralized `@ControllerAdvice` to provide consistent and clear error responses (e.g., 404 Not Found, 400 Bad Request).
* **Swagger/OpenAPI:** Integrated UI for API documentation and live testing.

---

## Architecture Overview

The project follows a **Layered Architecture** to ensure clean code and separation of concerns:

1. **Controllers:** Handle HTTP requests and manage API versioning (`/api/v1`).
2. **Services:** Contain the core business logic, including task lifecycle management.
3. **Repositories:** Manage data persistence with Spring Data JPA.
4. **DTOs (Data Transfer Objects):** Used for secure and optimized data exchange between the client and server.
5. **Config:** Contains security filters, CORS policies, and JWT settings.

---

## Key Features Implemented

* **JWT Auth Flow:** Registration, Login, and Token validation.
* **Soft Delete Logic:** Move tasks to an archive without permanent removal.
* **Performance Monitoring:** Real-time logging of method execution time via Spring AOP.
* **CORS Configuration:** Seamless integration with the React 19 Frontend.

---

## Getting Started

### Prerequisites

* JDK 21
* Maven 3.x
* MySQL Server

### Installation & Setup

1. **Database Configuration:**
   Create a database named `task_manager_db` and update `src/main/resources/application.properties` with your credentials:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password

```


2. **Build the Project:**
```bash
mvn clean install

```


3. **Run the Application:**
```bash
mvn spring-boot:run

```


4. **API Documentation:**
   Once running, access the Swagger UI at: `http://localhost:8080/swagger-ui/index.html`

---

## Contact

**Mohammad Ali Abu-Dalou**

* **Mobile:** +962790132315
* **Email:** abudalou.mohammad@gmail.com
* **Github:** https://github.com/mohammad-ali-abudalou/
* **LinkedIn:** https://www.linkedin.com/in/mohammad-ali-abudalou/

---
