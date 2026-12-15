from pages.login_page import LoginPage


VALID_PASSWORD = "secret_sauce"


def test_login_with_valid_credentials(driver):
    page = LoginPage(driver).open()
    page.login("standard_user", VALID_PASSWORD)

    assert page.inventory_title() == "Products"


def test_login_with_invalid_password_shows_error(driver):
    page = LoginPage(driver).open()
    page.login("standard_user", "wrong_password")

    assert "Username and password do not match" in page.error_text()


def test_locked_out_user_cannot_login(driver):
    page = LoginPage(driver).open()
    page.login("locked_out_user", VALID_PASSWORD)

    assert "locked out" in page.error_text().lower()


def test_login_without_username_shows_error(driver):
    page = LoginPage(driver).open()
    page.login("", VALID_PASSWORD)

    assert "Username is required" in page.error_text()


def test_login_without_password_shows_error(driver):
    page = LoginPage(driver).open()
    page.login("standard_user", "")

    assert "Password is required" in page.error_text()


def test_user_can_logout_after_login(driver):
    page = LoginPage(driver).open()
    page.login("standard_user", VALID_PASSWORD)
    assert page.inventory_title() == "Products"

    page.logout()
    assert driver.current_url.rstrip("/") == page.URL.rstrip("/")
