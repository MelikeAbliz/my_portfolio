# 06 - REST Assured API Automation

## Project Overview
This project demonstrates REST API test automation using Java, REST Assured, JUnit 5, and Maven.

The tests use JSONPlaceholder, a public fake REST API, to validate GET, POST, PUT, and DELETE requests.

## Technologies
- Java 21
- Maven
- REST Assured 5.5.6
- JUnit 5
- Hamcrest 3.0
- Jackson Databind

## API Under Test
Base URL: https://jsonplaceholder.typicode.com

## Test Scenarios

| Test | HTTP Method | Endpoint | Expected Status |
|---|---|---|---|
| Get all users | GET | /users | 200 |
| Get single user | GET | /users/1 | 200 |
| Create post | POST | /posts | 201 |
| Update post | PUT | /posts/1 | 200 |
| Delete post | DELETE | /posts/1 | 200 |

## Project Structure

```text
src/test/java/com/melike/qa
├── base
│   └── BaseTest.java
├── tests
│   ├── GetUsersTest.java
│   ├── GetSingleUserTest.java
│   ├── CreateUserTest.java
│   ├── UpdateUserTest.java
│   └── DeleteUserTest.java
└── utils
    └── TestData.java
```

## Test Results
- Total test scenarios: 5
- IntelliJ test execution: Passed
- Maven test execution: BUILD SUCCESS

## How to Run

Clone the portfolio repository:

```bash
git clone https://github.com/MelikeAbliz/my_portfolio.git
```

Navigate to the project:

```bash
cd 06_rest_assured_api_automation
```

Run all tests:

```bash
mvn clean test
```

## Important Note
JSONPlaceholder is a fake REST API for testing and demonstration purposes. POST, PUT, and DELETE requests simulate successful operations but do not permanently modify server data.

## Project Purpose
The purpose of this project is to demonstrate practical API automation skills, HTTP methods, response validation, JSON serialization, and reusable test configuration using REST Assured.