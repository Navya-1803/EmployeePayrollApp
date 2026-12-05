# Employee Payroll Application

## Overview

The Employee Payroll Application is a Spring Boot-based REST API designed to manage basic employee payroll information.

The application allows users to create employee records, retrieve employee details, and perform basic update operations using RESTful APIs.

It follows a layered architecture consisting of Controller, DTO, Model, and Service layers, separating request handling, data representation, and business logic.

## Technologies Used

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Testing:** JUnit 5, Mockito, Spring Boot Test, MockMvc
- **API Architecture:** REST API
- **Data Storage:** In-memory ArrayList

## Features

1. **Create Employee:** Add a new employee with name and salary information.
2. **Get All Employees:** Retrieve all employees stored in the application.
3. **Get Employee by ID:** Provides an endpoint for employee retrieval using an ID (currently returns a predefined response).
4. **Update Employee:** Create an updated employee data object using the provided name and salary.
5. **Delete Employee:** Provides an endpoint for employee deletion (currently returns a predefined response).

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.example.employeepayrollapp
│   │       ├── controller
│   │       │   └── EmployeePayrollController.java
│   │       ├── dto
│   │       │   └── EmployeeDTO.java
│   │       ├── model
│   │       │   └── EmployeePayrollData.java
│   │       ├── service
│   │       │   └── EmployeePayrollService.java
│   │       └── EmployeePayrollAppApplication.java
│   └── resources
│
└── test
    └── java
        └── com.example.employeepayrollapp
            ├── controller
            │   └── EmployeePayrollControllerTest.java
            ├── dto
            │   └── EmployeeDTOTest.java
            ├── model
            │   └── EmployeePayrollDataTest.java
            ├── service
            │   └── EmployeePayrollServiceTest.java
            └── EmployeePayrollAppApplicationTests.java
```

## REST API Endpoints

Base URL: `http://localhost:8080/employeepayrollservice`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Retrieve all employees |
| GET | `/get/{id}` | Return a predefined employee ID response |
| POST | `/create` | Create a new employee |
| PUT | `/update` | Create an updated employee data object |
| DELETE | `/delete/{id}` | Return a predefined deletion response |

## Sample JSON Request

### Create Employee

**POST** `/employeepayrollservice/create`

```json
{
    "name": "Navya",
    "salary": 50000
}
```

### Sample JSON Response

```json
{
    "name": "Navya",
    "salary": 50000.0
}
```

## Application Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and exposes REST API endpoints for employee operations.
- **DTO Layer:** Transfers employee information through name and salary attributes.
- **Model Layer:** Represents employee payroll information using name and salary.
- **Service Layer:** Implements business logic for creating employees, retrieving employee records, and generating updated employee objects.

## Testing

JUnit 5 and Mockito are used to test the application.

Testing covers:

- Default and parameterized constructors.
- Getter and setter methods.
- Employee creation and retrieval.
- Multiple employee records.
- Employee update object creation.
- Salary and name edge cases.
- REST API endpoint responses.
- JSON request and response handling.
- Spring Boot application context loading.

### Run Tests

```bash
mvn test
```

## How to Run the Application

**1. Clone the repository**

```bash
git clone <repository-url>
```

**2. Navigate to the project directory**

```bash
cd EmployeePayrollApp
```

**3. Build the project**

```bash
mvn clean install
```

**4. Run the application**

```bash
mvn spring-boot:run
```

**5. Access the application**

```text
http://localhost:8080/employeepayrollservice/
```

## Note

The application currently uses an in-memory ArrayList for employee storage.

The create and get-all operations are implemented using the service layer. The update operation currently creates and returns a new employee object without modifying an existing employee record. The get-by-ID and delete endpoints currently return predefined string responses rather than performing actual retrieval or deletion.

## Learning Outcomes

- Understanding Spring Boot application architecture.
- Creating RESTful APIs using Spring MVC.
- Working with HTTP methods and request mappings.
- Understanding DTO and Model classes.
- Implementing basic employee management operations.
- Working with Java Collections and ArrayList.
- Separating business logic using the Service layer.
- Writing unit and controller tests using JUnit 5 and Mockito.

---

**Project:** Employee Payroll Application  
**Framework:** Spring Boot  
**Language:** Java
