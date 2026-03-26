# Expense Tracker API

A full-stack backend project using Spring Boot and MySQL for an "Expense Tracker Application".

## Tech Stack
* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA (Hibernate)**
* **Spring Security with JWT Authentication**
* **MySQL Database**
* **Swagger OpenAPI**
* **Maven**

## Features Included
* Clean Architecture (Controller, Service, Repository, Entity, DTO)
* JWT Authentication mapping (Register, Login)
* Category Management (Add, Get, GetAll, Update, Delete)
* Expense Management (Add, Get, GetAll, Categorized Filter, Update, Delete)
* Monthly Expense Aggregation Data
* Global Exception Handling

## Project Setup

### 1. Prerequisites
- Java 17 Development Kit (JDK) installed.
- Maven installed.
- MySQL Database installed and running.

### 2. Configure Database
Create a database in your MySQL server:
```sql
CREATE DATABASE expense_tracker;
```
For table schema, you don't need to manually run queries unless needed, because `spring.jpa.hibernate.ddl-auto=update` in `application.properties` manages it. However, the exact schema is provided in `setup.sql`.

### 3. Application Properties (Local and Production)
The app uses environment variables for config. 
Update your system environment variables or set them in the IDE for the run configuration:
- `DB_HOST` (default: localhost)
- `DB_PORT` (default: 3306)
- `DB_NAME` (default: expense_tracker)
- `DB_USER` (default: root)
- `DB_PASSWORD` (default: root)
- `JWT_SECRET`
- `JWT_EXPIRATION`

*Note: The `application.properties` already contains default fallbacks that will work locally without modifying these env variables.*

### 4. Build and Run
Run through your IDE (IntelliJ / Eclipse / VSCode) or use Maven:
```sh
mvn clean install
mvn spring-boot:run
```

### 5. Swagger UI Documentation
Navigate to `http://localhost:8080/swagger-ui.html` for complete interactive API Documentation.

---

## Sample Postman Requests

### Authentication Options:

**1. Register User**
* **Method:** POST
* **URL:** `http://localhost:8080/api/auth/register`
* **Body (JSON):**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

**2. Login User**
* **Method:** POST
* **URL:** `http://localhost:8080/api/auth/login`
* **Body (JSON):**
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```
*(Copy the "accessToken" from the response and use it as Bearer Token for remaining endpoints)*

### Category Options (Requires Bearer Token):

**3. Add Category**
* **Method:** POST
* **URL:** `http://localhost:8080/api/categories`
* **Body (JSON):**
```json
{
  "name": "Food"
}
```

**4. Get All Categories**
* **Method:** GET
* **URL:** `http://localhost:8080/api/categories`

### Expense Options (Requires Bearer Token):

**5. Add Expense**
* **Method:** POST
* **URL:** `http://localhost:8080/api/expenses`
* **Body (JSON):**
```json
{
  "amount": 25.50,
  "description": "Lunch at McDonald's",
  "date": "2023-10-15",
  "categoryId": 1
}
```

**6. Get All User Expenses**
* **Method:** GET
* **URL:** `http://localhost:8080/api/expenses`

**7. Get Monthly Report**
* **Method:** GET
* **URL:** `http://localhost:8080/api/expenses/report/monthly`
