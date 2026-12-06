# Bank Microservices

A microservices-based banking application demonstrating service-to-service communication using **Netflix Eureka** (service discovery) and **Spring Cloud OpenFeign** (declarative HTTP client).

## Architecture

```
┌─────────────────┐     ┌──────────────────┐     ┌─────────────────────┐
│  Eureka Server  │     │ Accounts Service │     │   Deposit Service   │
│   (port 8761)   │     │   (port 8081)    │◄────│    (port 8082)      │
│                 │     │                  │     │                     │
│  Service        │     │  Manages         │     │  Handles deposits   │
│  Registry       │     │  bankacct table  │     │  via Feign client   │
└─────────────────┘     └──────────────────┘     └─────────────────────┘
         ▲                        ▲                        ▲
         │                        │                        │
         └────────────────────────┼────────────────────────┘
                                  │
                        ┌──────────────────┐
                        │ Withdraw Service │
                        │   (port 8083)    │
                        │                  │
                        │  Handles         │
                        │  withdrawals     │
                        │  via Feign client│
                        └──────────────────┘
```

## Modules

| Module | Port | Description |
|--------|------|-------------|
| `eureka-server` | 8761 | Service registry — all services register here |
| `accounts-service` | 8081 | CRUD operations on the `bankacct` table (MySQL) |
| `deposit-service` | 8082 | Deposit endpoint — calls Accounts Service via OpenFeign |
| `withdraw-service` | 8083 | Withdraw endpoint — calls Accounts Service via OpenFeign |
| `bank-common` | — | Shared DTOs and exceptions used by all services |

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.0+ running on `localhost:3306` with database `vkydb`
- The `bankacct` table must exist (same schema as the original monolith)

## Database

All services share the same MySQL database (`vkydb`) and `bankacct` table:

```sql
CREATE TABLE bankacct (
    acct_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    balance DOUBLE,
    pin INT
);
```

## How to Run

### 1. Build all modules

```bash
cd microservices
mvn clean install
```

### 2. Start Eureka Server (first)

```bash
cd eureka-server
mvn spring-boot:run
```

Verify at: http://localhost:8761

### 3. Start Accounts Service

```bash
cd accounts-service
mvn spring-boot:run
```

### 4. Start Deposit Service

```bash
cd deposit-service
mvn spring-boot:run
```

### 5. Start Withdraw Service

```bash
cd withdraw-service
mvn spring-boot:run
```

> **Tip:** You can also run all services from your IDE by running each `*Application` main class.

## API Endpoints

### Accounts Service (port 8081)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/accounts` | List all accounts |
| GET | `/api/accounts/{id}` | Get account by ID |
| POST | `/api/accounts` | Create account |
| PUT | `/api/accounts/{id}/balance` | Update balance |
| DELETE | `/api/accounts/{id}` | Delete account |

### Deposit Service (port 8082)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/deposit/{accountId}` | Deposit amount into account |

**Request body:**
```json
{
  "amount": 500.00
}
```

### Withdraw Service (port 8083)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/withdraw/{accountId}` | Withdraw amount from account |

**Request body:**
```json
{
  "amount": 200.00
}
```

## Service-to-Service Communication Flow

### Deposit Flow
1. Client calls `POST /api/deposit/{accountId}` on **Deposit Service** (port 8082)
2. Deposit Service uses **OpenFeign** `AccountClient` to call `GET /api/accounts/{id}` on **Accounts Service** (discovered via Eureka)
3. Deposit Service calculates new balance = current balance + amount
4. Deposit Service calls `PUT /api/accounts/{id}/balance` on **Accounts Service** via Feign
5. Accounts Service updates the `bankacct` table in MySQL and returns the updated account
6. Deposit Service returns the updated account to the client

### Withdraw Flow
1. Client calls `POST /api/withdraw/{accountId}` on **Withdraw Service** (port 8083)
2. Withdraw Service uses **OpenFeign** `AccountClient` to call `GET /api/accounts/{id}` on **Accounts Service**
3. Withdraw Service checks if balance >= amount (throws `InsufficientFundsException` if not)
4. Withdraw Service calculates new balance = current balance - amount
5. Withdraw Service calls `PUT /api/accounts/{id}/balance` on **Accounts Service** via Feign
6. Accounts Service updates the `bankacct` table and returns the updated account
7. Withdraw Service returns the updated account to the client

## Key Technologies

- **Spring Boot 3.3.5** — application framework
- **Spring Cloud 2023.0.3** — microservices infrastructure
- **Netflix Eureka** — service discovery and registration
- **Spring Cloud OpenFeign** — declarative REST client for service-to-service calls
- **Spring Data JPA** — database access (Accounts Service only)
- **MySQL** — shared database
- **Java 17**
