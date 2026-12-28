# Retail Store API

A RESTful retail store backend built with Spring Boot 3 and Java 17. It uses Spring Security with JWT authentication, Spring Data JPA, and MySQL.

## Features

- User registration and login
- JWT-based API authentication
- Product and category management
- Password encryption with BCrypt
- MySQL persistence

## Tech Stack

- Java 17
- Spring Boot 3.4.5
- Spring Web
- Spring Security
- Spring Data JPA
- MySQL
- JJWT 0.11.5
- Maven
- Lombok

## Project Structure

```text
src/
  main/
    java/com/retail/retail_store/
      config/        # Security configuration
      controllers/   # REST controllers
      model/         # JPA entities and request/response models
      repository/    # Spring Data repositories
      security/      # JWT authentication filter
      service/       # Business and JWT services
    resources/
      application.properties
  test/
```

## Prerequisites

- JDK 17 or newer
- Maven 3.8+ or the included Maven wrapper
- MySQL 8+

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE retail_store;
```

The application is configured in `src/main/resources/application.properties`. For local development, update the datasource settings as needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/retail_store
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Do not commit real database credentials. Prefer environment variables or a local, untracked configuration for sensitive values.

## Running the Application

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### macOS or Linux

```bash
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080` by default.

## Test Credentials

The application creates an initial administrator account when the database is available:

- Username: `admin`
- Password: `admin123`

Change these credentials before deploying the application.

## API Endpoints

### Authentication

| Method | Endpoint | Access | Description |
| --- | --- | --- | --- |
| POST | `/auth/register` | Public | Register a user |
| POST | `/auth/login` | Public | Authenticate and receive a JWT |

Register a user:

```json
POST /auth/register
Content-Type: application/json

{
  "username": "customer1",
  "password": "password123"
}
```

Log in:

```json
POST /auth/login
Content-Type: application/json

{
  "username": "customer1",
  "password": "password123"
}
```

The login response contains a JWT token:

```json
{
  "token": "YOUR_JWT_TOKEN"
}
```

Use the token for protected endpoints:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

### Categories

| Method | Endpoint | Access | Description |
| --- | --- | --- | --- |
| GET | `/api/categories` | Authenticated | List categories |
| GET | `/api/categories/{id}` | Authenticated | Get a category |
| POST | `/api/categories` | Authenticated | Create a category |

Example:

```json
POST /api/categories
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json

{
  "name": "Electronics"
}
```

### Products

| Method | Endpoint | Access | Description |
| --- | --- | --- | --- |
| GET | `/api/products` | Authenticated | List products |
| GET | `/api/products/{id}` | Authenticated | Get a product |
| POST | `/api/products` | Authenticated | Create a product |
| DELETE | `/api/products/{id}` | Authenticated | Delete a product |

Example:

```json
POST /api/products
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json

{
  "name": "Wireless Mouse",
  "description": "USB wireless mouse",
  "price": 24.99,
  "stock": 50,
  "category": {
    "id": 1
  }
}
```

## Running Tests

```powershell
.\mvnw.cmd test
```
