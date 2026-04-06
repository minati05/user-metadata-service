<<<<<<< HEAD
# User Metadata Service

## Overview
User Metadata Service is a Spring Boot REST API that allows creation and retrieval of user metadata.

This service demonstrates **reliable backend system design** with features such as:

- Idempotent user creation
- Retry mechanism
- Circuit breaker protection
- Metrics and monitoring
- Structured logging
- Docker container support

The goal of this project is to build a **resilient microservice** that follows production-ready backend practices.

---

# Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Micrometer Metrics
- Resilience4j Circuit Breaker
- Spring Retry
- Docker
- Maven


# API Endpoints

## Create User

POST '/user'

### Request Body

   json
{
  "userId": "1",
  "name": "Minati",
  "email": "minati@gmail.com",
  "phone": "9876543210"
}


### Response

   json
{
  "userId": "1",
  "name": "Minati",
  "email": "minati@gmail.com",
  "phone": "9876543210"
}


---

## Get User

GET '/user/{id}'

Example:

GET /user/1


### Response

  json
{
  "userId": "1",
  "name": "Minati",
  "email": "minati@gmail.com",
  "phone": "9876543210"
}


---

# Idempotency

The service ensures **idempotent user creation**.

If a request attempts to create a user with an existing `userId`, the service will return the existing record instead of creating a duplicate.

---

# Retry Mechanism

Retry is implemented using **Spring Retry**.

Configuration:

- Maximum attempts: 3
- Exponential backoff enabled

This helps the service recover from **temporary database failures**.

---

# Circuit Breaker

Circuit breaker is implemented using **Resilience4j**.

Purpose:

- Prevent cascading failures
- Stop calling database when failure rate becomes high
- Return fallback response when system is unstable

Circuit breaker states:

- CLOSED
- OPEN
- HALF-OPEN

---

# Metrics

Metrics are implemented using **Micrometer**.

Custom metrics:

- total_requests
- success_count
- failure_count
- request_latency_ms

Metrics endpoint:

```
http://localhost:8080/actuator/metrics
```

---

# Logging

Structured logging is implemented using a **request logging filter**.

Each request logs:

- Request ID
- API endpoint
- HTTP status
- Request latency

Example log:

RequestID=abc123 URI=/user Status=200 Latency=40ms


---

# Running the Application

## Run using Maven

Build project:

mvn clean install

Run application:

mvn spring-boot:run


Application runs at:
http://localhost:8080

Application will be available at:

http://localhost:8080


# Monitoring Endpoints

Spring Boot Actuator provides monitoring endpoints.

Examples:


/actuator/health
/actuator/metrics
/actuator/circuitbreakers


---

Note:
Dockerfile is provided for containerization.
Due to some limitations in system Docker could not be installed,
but the application can be containerized using the provided Dockerfile.

# Author

Minati Sahoo

Java Backend Developer  
Spring Boot | Microservices | Observability | Reliability
=======
# user-metadata-service
Spring Boot User Metadata Service with Retry, Circuit Breaker, Metrics, and Logging
>>>>>>> be69b2596252cae1a001dad8117a773a5f4976da
