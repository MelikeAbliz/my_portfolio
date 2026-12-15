# Python + Selenium + pytest Login Automation

A beginner-friendly UI automation project for the SauceDemo demo website.

## What this project tests
- Successful login with a valid account
- Login rejection with an invalid password
- Login rejection for a locked-out account
- Validation when the username is empty
- Validation when the password is empty
- Successful logout

## Tech stack
- Python 3.10+
- Selenium 4
- pytest

## Setup (macOS)

1. Install Python 3 from https://www.python.org/downloads/ if needed.
2. Open Terminal and move into this project folder:
   ```bash
   cd ~/Downloads/qa-portfolio-python-selenium
   ```
   If you extracted it somewhere else, use that folder's path.
3. Create and activate a virtual environment:
   ```bash
   python3 -m venv .venv
   source .venv/bin/activate
   ```
4. Install dependencies:
   ```bash
   python3 -m pip install -r requirements.txt
   ```
5. Run the tests:
   ```bash
   pytest -v
   ```

Selenium 4.6+ uses Selenium Manager to obtain a compatible browser driver automatically in most standard setups. Google Chrome should be installed.

## Demo credentials
- Standard user: `standard_user`
- Locked-out user: `locked_out_user`
- Password: `secret_sauce`

These are public demo credentials for SauceDemo, not real account credentials.

## Expected outcome
The tests are designed to pass against the demo site when it is available and its UI has not changed. Actual results must be recorded only after running the suite.

## Project structure
```text
qa-portfolio-python-selenium/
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

## Portfolio note
This is a learning project against a public demo application. It is not evidence of testing a production system. Add a screenshot or a short test-run summary after you execute the tests locally.
