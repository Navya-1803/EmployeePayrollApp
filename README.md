# Employee Payroll App

A Spring Boot REST API application developed incrementally through multiple Use Cases (UC1–UC2). Each use case is implemented in a separate Git branch to demonstrate the progressive development of the Employee Payroll application.

## Project Overview

The Employee Payroll App is a Spring Boot REST API designed to handle Employee Payroll requests from the Employee Payroll UI.

The application provides REST endpoints for different HTTP methods and is configured to connect with a PostgreSQL database.

The project follows a layered architecture that will be extended as new Use Cases are implemented:

Controller -> Service -> Repository

## Branch Structure

| Branch | Description |
|---|---|
| `main` | Default/main branch of the repository |
| `develop` | Contains the initial Spring Boot project structure |
| `feature/UC1-RESTController` | Creates the Employee Payroll REST Controller and implements GET, POST, PUT, and DELETE endpoints |
| `feature/UC2-DatabaseConnection` | Configures PostgreSQL database connectivity using Spring Data JPA and verifies REST API communication |

## Database:

```text
PostgreSQL
Database: payroll_service
Port: 5432
