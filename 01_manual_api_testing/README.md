# Manual Testing & API Testing Portfolio

**Role:** Junior QA Tester  
**Project Type:** Practice Portfolio Project  
**Focus:** Manual Testing, Test Case Design, Bug Reporting, REST API Testing, Postman

## Project Overview

This project demonstrates practical software testing skills through manual testing documentation and API testing.

The project includes:

- 20 manual test cases for the SauceDemo demo web application.
- 5 illustrative bug reports for practicing defect documentation.
- A Postman collection for testing the JSONPlaceholder REST API.

**Important:** The bug reports are practice examples and do not represent verified defects found in the live application.

## Applications and Tools

| Application / Tool | Purpose |
|---|---|
| SauceDemo | Manual web testing practice |
| JSONPlaceholder | REST API testing practice |
| Postman | API requests and automated assertions |
| GitHub | Version control and portfolio presentation |

## Project Structure

```text
01_manual_api_testing/
├── README.md
├── manual-testing/
│   └── test-cases.csv
├── bug-reports/
│   ├── README.md
│   └── bug-reports.md
└── api-testing/
    ├── README.md
    ├── jsonplaceholder.postman_collection.json
    └── jsonplaceholder.postman_environment.json
```

## 1. Manual Testing

The project contains 20 test cases covering:

- Login validation
- Inventory and product details
- Product sorting
- Shopping cart functionality
- Checkout form validation
- Order completion

**Test Environment:**
- Application: https://www.saucedemo.com/
- Username: `standard_user`
- Password: `secret_sauce`

The test cases are documented in CSV format and can be opened using spreadsheet applications or imported into test management tools.

**Execution Status:** Test cases are initially marked as Not Run. Actual results and statuses should be updated after executing each test.

## 2. Bug Reporting

The project includes five sample bug reports demonstrating defect documentation practices.

Each example is marked **Example – Not Verified**.

These examples should not be presented as actual application defects unless independently reproduced and supported by evidence.

## 3. API Testing with Postman

The Postman collection tests the JSONPlaceholder REST API.

**HTTP methods covered:**
- GET
- POST
- PUT
- PATCH
- DELETE

The collection includes assertions for HTTP status codes, response fields, and response types.

**Test Results:**

| Metric | Result |
|---|---:|
| Passed | 21 |
| Failed | 0 |

**Result:** 21 API assertions passed successfully in Postman.

### How to Run

1. Open Postman.
2. Import the collection and environment JSON files from the `api-testing` folder.
3. Select the `JSONPlaceholder – Portfolio` environment.
4. Run the collection.

**Note:** JSONPlaceholder is a mock API. POST, PUT, PATCH, and DELETE operations return simulated responses and do not permanently modify database records.

## Skills Demonstrated

- Manual Testing
- Test Case Design
- Positive and Negative Testing
- Boundary and Validation Testing
- Bug Reporting and Defect Documentation
- REST API Testing
- HTTP Methods and Status Codes
- Postman Collections and Test Scripts
- GitHub Project Organization

## Author

GitHub: https://github.com/MelikeAbliz
