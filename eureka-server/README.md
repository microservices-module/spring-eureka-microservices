# Eureka Server

This module is a Spring Boot application that acts as a service registry using Netflix Eureka. It enables microservices to register themselves and discover other services for communication.

## Features
- Service registry and discovery
- Centralized metadata for microservices
- Spring Cloud Netflix Eureka integration

## Technologies
- Java 21
- Spring Boot 3.3.x
- Spring Cloud Netflix Eureka

## How to Run
1. Navigate to the `eureka-server` directory.
2. Run:
   ```
   mvn clean install
   mvn spring-boot:run
   ```
3. Eureka dashboard: `http://localhost:8761`

## Usage
Register other microservices (clients) with this server to enable service discovery in your architecture.
