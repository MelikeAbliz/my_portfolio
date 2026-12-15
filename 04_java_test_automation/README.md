
# Java QA Automation

A Java-based test automation project demonstrating unit testing with JUnit 5 and mocking with Mockito.

## Technologies Used

- Java 21
- Maven
- JUnit 5
- Mockito

## Project Structure

```text
java-qa-automation/
├── src/
│   ├── main/java/
│   │   ├── Calculator.java
│   │   ├── PaymentService.java
│   │   └── PaymentGateway.java
│   └── test/java/
│       ├── CalculatorTest.java
│       └── PaymentServiceTest.java
├── pom.xml
└── README.md
```

## Test Scenarios

### Calculator Tests
- Verify addition of two numbers.
- Verify subtraction of two numbers.

### PaymentService Tests
- Verify successful payment processing.
- Verify failed payment processing.
- Mock PaymentGateway using Mockito.
- Verify interactions with the mocked dependency.

## How to Run Tests

Make sure Java 21 and Maven are installed.

Run all tests:

```bash
mvn test
```

## Test Results

- Total tests: 4
- Passed: 4
- Failed: 0
- Errors: 0

**Build Status: SUCCESS**

## Key Skills Demonstrated

- Java programming
- JUnit 5 unit testing
- Mockito mocking and verification
- Maven project management
- Test assertions
