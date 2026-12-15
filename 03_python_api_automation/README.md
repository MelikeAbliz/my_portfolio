# Python API Test Automation

## Project Overview

This project demonstrates API test automation using Python, Requests, and pytest.

The tests are performed against [JSONPlaceholder](https://jsonplaceholder.typicode.com/), a public practice REST API.

## Technologies

- Python 3.11
- Requests
- pytest
- REST API
- JSON

## Test Scenarios

The project includes five automated API test scenarios:

1. **GET Single Post:** Verify that a specific post can be retrieved successfully.
2. **GET All Posts:** Verify that the API returns the expected list of posts.
3. **POST Create Post:** Verify the creation response and returned data.
4. **PUT Update Post:** Verify the update response and returned data.
5. **DELETE Post:** Verify the delete response.

## Test Execution

Run the tests with:

```bash
pytest
```

## Test Results

| Metric | Result |
|---|---:|
| Total Tests | 5 |
| Passed | 5 |
| Failed | 0 |
| Execution Time | 2.61 seconds |

**Result: All 5 tests passed successfully.**

## Important Note

JSONPlaceholder is a practice API. POST, PUT, and DELETE operations are simulated and do not permanently modify database records.
