# User Management Client Microservice (userms-client)

This module is a Spring Boot microservice that acts as a client to the user management service (`userms`). It consumes the user API and demonstrates inter-service communication in a microservices architecture.

## Features
- Consumes userms API endpoints
- REST client configuration
- Eureka client for service registration
- WebFlux support for reactive programming

## Technologies
- Java 21
- Spring Boot 3.3.x
- Spring WebFlux
- Spring Cloud Netflix Eureka

## How to Run
1. Navigate to the `userms-client` directory.
2. Run:
   ```
   mvn clean install
   mvn spring-boot:run
   ```
3. API base URL: `http://localhost:8081/api/client/users`

## Usage
Use this service to interact with the user management microservice and demonstrate client-side service consumption in your architecture.
