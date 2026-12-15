# Python UI Test Automation with Selenium and pytest

## Project Overview

This project demonstrates UI test automation using Python, Selenium WebDriver, and pytest.

The tests are performed on [SauceDemo](https://www.saucedemo.com/), a public demo e-commerce application.

The project uses the **Page Object Model (POM)** design pattern to improve test organization and maintainability.

## Test Scenarios

The project includes six automated test cases:

1. Successful login with valid credentials.
2. Login rejection with an invalid password.
3. Login rejection for a locked-out user.
4. Validation when the username is empty.
5. Validation when the password is empty.
6. Successful logout.

## Technologies

- Python 3.11
- Selenium WebDriver 4
- pytest
- Page Object Model (POM)
- Google Chrome

## Project Structure

```text
02_python_selenium/
├── pages/
│   ├── __init__.py
│   └── login_page.py
├── tests/
│   ├── __init__.py
│   └── test_login.py
├── conftest.py
├── requirements.txt
├── pytest.ini
└── README.md
```

## Setup and Installation (macOS)

1. Navigate to the project directory:

```bash
cd ~/Downloads/my_portfolio/02_python_selenium
```

2. Create a virtual environment:

```bash
python3 -m venv .venv
```

3. Activate the virtual environment:

```bash
source .venv/bin/activate
```

4. Install dependencies:

```bash
python3 -m pip install -r requirements.txt
```

5. Run the automated tests:

```bash
pytest -v
```

Selenium Manager automatically handles compatible browser driver setup in most standard environments. Google Chrome must be installed.

## Test Results

| Metric | Result |
|---|---:|
| Total Tests | 6 |
| Passed | 6 |
| Failed | 0 |
| Execution Time | 32.08 seconds |

**Result: All 6 automated tests passed successfully.**

## Demo Credentials

- Standard user: `standard_user`
- Locked-out user: `locked_out_user`
- Password: `secret_sauce`

These are publicly available demo credentials and are not real account credentials.

## Portfolio Note

This is a learning project developed against a public demo application. It demonstrates practical experience with UI test automation, Selenium WebDriver, pytest, and the Page Object Model. It does not represent testing performed on a production system.
