# User Management Microservice (userms)

This module is a Spring Boot microservice for managing user data. It provides RESTful APIs for user CRUD operations and registers itself with Eureka for service discovery.

## Features
- User CRUD operations
- RESTful API endpoints
- JPA/Hibernate integration
- Eureka client for service registration
- H2 in-memory database for development

## Technologies
- Java 21
- Spring Boot 3.3.x
- Spring Data JPA
- Spring Cloud Netflix Eureka

## How to Run
1. Navigate to the `userms` directory.
2. Run:
   ```
   mvn clean install
   mvn spring-boot:run
   ```
3. API base URL: `http://localhost:8080/api/users`

## Usage
Use this service to manage user data in your microservices architecture. It can be consumed by other services such as `userms-client`.
