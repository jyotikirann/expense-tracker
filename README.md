# Expense Tracker API

A simple REST API for tracking expenses, built with Spring Boot and PostgreSQL.

## Tech Stack

- Java 17
- Spring Boot 4.0.6
- Spring Data JPA
- PostgreSQL
- Gradle

## Prerequisites

- Java 17+
- PostgreSQL running on `localhost:5432` with a database named `expense`

## Setup

1. Clone the repository

2. Set the database password as an environment variable:
   ```bash
   export DB_PASSWORD=your_password
   ```

3. Run the application:
   ```bash
   ./gradlew bootRun
   ```

The server starts at `http://localhost:8080`.

## API Endpoints

### Create Expense

```
POST /expenses
Content-Type: application/json
Idempotency-Key: <optional-unique-key>
```

**Request Body:**
```json
{
  "amount": 49.99,
  "category": "Food",
  "description": "Grocery shopping",
  "date": "2025-01-15"
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "amount": 49.99,
  "category": "Food",
  "description": "Grocery shopping",
  "date": "2025-01-15"
}
```

### Get Expenses (Paginated)

```
GET /expenses?page=0&size=10&sort=date,desc
GET /expenses?category=Food&page=0&size=10
```

**Response:** `200 OK`
```json
{
  "content": [
    {
      "id": 1,
      "amount": 49.99,
      "category": "Food",
      "description": "Grocery shopping",
      "date": "2025-01-15"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0
}
```

## Features

- **Bean Validation** — Request payloads are validated using Jakarta Validation annotations
- **Pagination** — GET endpoint supports `page`, `size`, and `sort` query parameters
- **Idempotency** — POST requests support an optional `Idempotency-Key` header to prevent duplicate expense creation
- **Global Exception Handling** — Structured JSON error responses for validation errors, not-found, and unexpected failures

## Error Response Format

```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "amount": "Amount must be positive",
    "category": "Category is required"
  },
  "timestamp": "2025-01-15T10:30:00"
}
```

## Project Structure

```
src/main/java/com/expense/tracker/
├── controller/          # REST controllers
├── dto/                 # Request/Response DTOs
├── entity/              # JPA entities
├── exception/           # Custom exceptions & global handler
├── repository/          # Spring Data repositories
├── service/             # Service interfaces
├── serviceImpl/         # Service implementations
└── util/                # Mappers and utilities
```
