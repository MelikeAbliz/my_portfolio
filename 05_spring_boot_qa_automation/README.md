# 05 - Spring Boot QA Automation

## Project Overview
This project demonstrates backend test automation using Spring Boot, Java, JUnit 5, Mockito, and MockMvc.

The application provides REST API endpoints for managing users, including retrieving and creating users. It also includes input validation and Spring Security configuration.

## Technologies
- Java 21
- Spring Boot 3.5.7
- Maven
- JUnit 5
- Mockito
- MockMvc
- Spring Data JPA
- H2 Database
- Spring Security
- Jakarta Validation

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/hello` | Health check |
| GET | `/api/users` | Retrieve all users |
| POST | `/api/users` | Create a new user |

## Test Coverage
The project includes tests for:
- Retrieving all users
- Creating a user
- Rejecting users with blank names
- Additional controller validation behavior

## Test Results

**Total Tests:** 4  
**Passed:** 4  
**Failed:** 0  
**Errors:** 0  
**Skipped:** 0

**Build Status:** SUCCESS

## How to Run

Clone the repository:

```bash
git clone https://github.com/MelikeAbliz/my_portfolio.git
```

Navigate to the project folder:

```bash
cd 05_spring_boot_qa_automation
```

Run tests:

```bash
mvn clean test
```

Run the application:

```bash
mvn spring-boot:run
```

## Project Purpose
The purpose of this project is to practice backend development and API test automation with Spring Boot, including REST controllers, validation, mocking, and automated testing.
