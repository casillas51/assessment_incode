# Backend Assignment Service

## Overview

Backend Assignment Service is a Spring Boot application designed to retrieve company information from external providers while applying caching, persistence, resilience, and auditing mechanisms.

The application implements:

- Company lookup through external providers.
- Fallback strategy between Free and Premium providers.
- Audit persistence in MySQL.
- Payload persistence in MongoDB.
- Distributed caching using Redis.
- Application monitoring through Spring Boot Actuator.
- OpenAPI / Swagger documentation.
- Database versioning and migrations using Flyway.
- Code coverage reporting using JaCoCo.
- Unit and integration testing using JUnit, Mockito, and Testcontainers.

---

# Technical Requirements

## Required Software

| Component | Version |
|------------|----------|
| Java | 21 |
| Maven | 3.9+ |
| Docker | 24+ |
| Docker Compose | 2.x |

---

# Main Technologies

| Technology | Version |
|------------|----------|
| Spring Boot | 3.5.14 |
| Spring Cloud | 2025.0.0 |
| MySQL | 8.x |
| MongoDB | 7.x |
| Redis | 7.x |
| Flyway | Included |
| SpringDoc OpenAPI | 2.8.17 |
| MapStruct | 1.6.2 |
| Lombok | 1.18.38 |
| Testcontainers | 1.20.6 |
| JaCoCo | 0.8.12 |

---

# Architecture

The solution is composed of the following functional layers:

## Controllers

Expose the REST endpoints of the application.

## Services

Implement the business logic.

### FreeCompanyService

Handles communication with the Free provider.

### PremiumCompanyService

Handles communication with the Premium provider.

### BackendCompanySearchService

Orchestrates the complete business flow:

1. Validate previous requests.
2. Check Redis cache.
3. Query the Free provider.
4. Fallback to Premium provider if needed.
5. Persist results.
6. Store results in cache.

## Persistence Layer

### MySQL

Stores audit and verification records.

### MongoDB

Stores complete provider payloads.

### Redis

Stores cached responses.

---

# Local Development Setup

## Clone the Repository

```bash
git clone <repository-url>

cd backend-assessment
```

## Build the Project

```bash
mvn clean package
```

---

# Running the Application Locally

## Start Required Services

```bash
docker compose up -d
```

Required services:

- MySQL
- MongoDB
- Redis

## Run the Application

```bash
mvn spring-boot:run
```

or

```bash
java -jar target/backend-assessment-1.0.0.jar
```

---

# Running with Docker

## Build the Docker Image

```bash
docker build -t backend-assessment .
```

## Run the Container

```bash
docker run -d \
  --name backend-assessment \
  -p 8089:8089 \
  backend-assessment
```

---

# API Endpoints

## Backend Search

```http
GET /api/v1/backend-service
```

### Required Parameters

| Parameter | Required |
|------------|----------|
| verificationId | Yes |
| query | Yes |

Example:

```http
GET /api/v1/backend-service?verificationId=123&query=25
```

---

# API Documentation

Swagger UI:

```text
http://localhost:8089/swagger-ui/index.html
```

OpenAPI Specification:

```text
http://localhost:8089/v3/api-docs
```

---

# Health Monitoring

```text
http://localhost:8089/actuator/health
```

---

# Databases

## MySQL

Used to store:

- Verification ID
- Search Query
- Source Provider
- HTTP Status
- Request Timestamp

## MongoDB

Used to store:

- Complete provider payloads
- Associated metadata

## Redis

Used for:

- Free provider cache
- Premium provider cache
- Backend service cache

---

# Testing

## Unit Tests

Run:

```bash
mvn test
```

Frameworks:

- JUnit 5
- Mockito

## Integration Tests

Run:

```bash
mvn verify
```

Frameworks:

- Spring Boot Test
- Testcontainers
- MySQL Container
- MongoDB Container
- Redis Container

---

# Code Coverage

Generate coverage reports:

```bash
mvn clean verify
```

Coverage report location:

```text
target/site/jacoco/index.html
```

---

# Logging

The application uses structured logging through:

- Logback
- Logstash Encoder

Logs include:

- Verification ID
- Provider Source
- Request Path
- HTTP Method
- HTTP Status Code

---

# Actuator Endpoints

Available endpoints:

```text
/actuator/health
/actuator/info
```

These endpoints provide visibility into:

- MySQL connectivity
- MongoDB connectivity
- Redis connectivity
- Application version information
- Overall application status

---

# Design Decisions

## Provider Fallback Strategy

The application first attempts to retrieve information from the Free provider. If the provider returns no results or becomes unavailable, the request is automatically redirected to the Premium provider.

## Redis Caching

Redis is used as the first layer of response retrieval in order to reduce latency and avoid unnecessary calls to external providers.

## Flyway Database Migrations

Flyway is responsible for versioning and automatically applying database schema changes during application startup.

## Testcontainers

Integration tests rely on Testcontainers to provide isolated and reproducible environments for MySQL, MongoDB, and Redis.

## MapStruct

MapStruct is used to simplify and standardize DTO-to-Entity and Entity-to-DTO mappings while reducing boilerplate code.

---

# Author

J. Antonio Casillas

Backend Assignment Service

Version: 1.0.0  - May 2026
