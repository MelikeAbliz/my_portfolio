# QA Portfolio – Manual & API Testing

**Role:** Junior QA Tester  
**Project type:** Practice portfolio project  
**Focus:** Manual testing, test case design, bug reporting, REST API testing, Postman

## Project overview

This repository demonstrates foundational software testing skills through:
- 20 manual test cases for the SauceDemo demo web application.
- 5 **illustrative / practice** bug reports showing how defects should be documented.
- A Postman collection for testing the JSONPlaceholder REST API.

> **Important:** The bug reports in this repository are examples for learning documentation standards. They are not claims that these defects were observed in the live SauceDemo application. Execute the relevant tests and replace example findings with verified observations before presenting them as actual defects.

## Applications and tools

| Item | Purpose |
|---|---|
| SauceDemo – https://www.saucedemo.com/ | Manual web testing practice |
| JSONPlaceholder – https://jsonplaceholder.typicode.com/ | REST API testing practice |
| Postman | API requests and automated assertions |
| GitHub | Version control and portfolio presentation |

## Repository structure

```text
qa-portfolio-manual-api-testing/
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

## Manual testing

The test cases cover:
- Login validation
- Inventory and product details
- Sorting
- Shopping cart
- Checkout form validation
- Order completion

**Test data for SauceDemo practice:**
- URL: https://www.saucedemo.com/
- Username: `standard_user`
- Password: `secret_sauce`

These are publicly documented demo credentials. Do not use them on any other website.

Open `manual-testing/test-cases.csv` with a spreadsheet application or import it into a test management tool.

### Execution status

The test cases are a test design deliverable. Their status is set to **Not Run** until you execute them yourself. Update Actual Result and Status based on what you observe.

## Bug reporting

Open `bug-reports/bug-reports.md` for five sample defect reports. They are deliberately marked **Example – Not Verified**. Before describing any issue as a real finding, reproduce it on the application and record the actual browser, environment, steps, and evidence.

## API testing with Postman

Import these files into Postman:
1. `api-testing/jsonplaceholder.postman_collection.json`
2. `api-testing/jsonplaceholder.postman_environment.json`

Select the **JSONPlaceholder – Portfolio** environment and run the collection.

The collection includes GET, POST, PUT, PATCH, and DELETE examples with assertions for status codes, response fields, and response types.

> JSONPlaceholder is a mock API. Write operations return simulated responses and do not persist data like a production backend.

## Skills demonstrated

- Manual testing and test design
- Positive and negative testing
- Boundary and validation testing
- Defect documentation
- REST API methods and HTTP status codes
- Postman test scripts and assertions
- Basic test documentation and GitHub project organization

## Author

Add your name and professional contact details here if you want to make them public. Never publish passwords, private tokens, or personal documents in this repository.
