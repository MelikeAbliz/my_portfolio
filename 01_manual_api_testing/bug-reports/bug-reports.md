# Sample Bug Reports – SauceDemo Practice

> **Disclosure:** All five reports below are hypothetical documentation exercises marked **Example – Not Verified**. They are not claims about the current live website. Execute the relevant test and replace each example with verified evidence before reporting it as an actual defect.

## BUG-001 – Login accepts an invalid password

- **Status:** Example – Not Verified
- **Module:** Login
- **Severity:** Critical (if reproduced)
- **Priority:** High (if reproduced)
- **Environment:** Record browser, browser version, OS, and test date during execution.
- **Preconditions:** User is on the SauceDemo login page.
- **Steps to reproduce:**
  1. Enter a valid username.
  2. Enter an incorrect password.
  3. Click **Login**.
- **Expected result:** Authentication is rejected and a clear error message is displayed.
- **Example actual result:** The user is redirected to the inventory page despite the incorrect password.
- **Evidence:** Not attached – hypothetical example.
- **Test data:** Use demo credentials only; never test credentials on unrelated sites.

## BUG-002 – Product sorting displays an incorrect order

- **Status:** Example – Not Verified
- **Module:** Inventory / Sorting
- **Severity:** Major (if reproduced)
- **Priority:** Medium (if reproduced)
- **Environment:** Record browser, browser version, OS, and test date during execution.
- **Preconditions:** User is logged in and the inventory page is open.
- **Steps to reproduce:**
  1. Open the product sort dropdown.
  2. Select **Price (low to high)**.
  3. Compare the displayed prices from top to bottom.
- **Expected result:** Product prices are sorted in ascending numerical order.
- **Example actual result:** One or more products appear out of order.
- **Evidence:** Not attached – hypothetical example.

## BUG-003 – Cart badge is not updated after removing a product

- **Status:** Example – Not Verified
- **Module:** Shopping Cart
- **Severity:** Major (if reproduced)
- **Priority:** Medium (if reproduced)
- **Environment:** Record browser, browser version, OS, and test date during execution.
- **Preconditions:** User is logged in and on the inventory page.
- **Steps to reproduce:**
  1. Add one product to the cart.
  2. Confirm the cart badge displays 1.
  3. Click **Remove** for that product.
- **Expected result:** The product is removed and the cart badge is cleared or updated to 0.
- **Example actual result:** The product is removed but the badge continues to display 1.
- **Evidence:** Not attached – hypothetical example.

## BUG-004 – Checkout continues when required customer information is missing

- **Status:** Example – Not Verified
- **Module:** Checkout
- **Severity:** Critical (if reproduced)
- **Priority:** High (if reproduced)
- **Environment:** Record browser, browser version, OS, and test date during execution.
- **Preconditions:** User has at least one product in the cart and has opened checkout information.
- **Steps to reproduce:**
  1. Leave one or more required fields empty.
  2. Click **Continue**.
- **Expected result:** The application blocks progression and displays field validation.
- **Example actual result:** The user proceeds to the overview page without completing required fields.
- **Evidence:** Not attached – hypothetical example.

## BUG-005 – Order confirmation is displayed without a completed checkout

- **Status:** Example – Not Verified
- **Module:** Checkout / Order Confirmation
- **Severity:** Critical (if reproduced)
- **Priority:** High (if reproduced)
- **Environment:** Record browser, browser version, OS, and test date during execution.
- **Preconditions:** User has started checkout.
- **Steps to reproduce:**
  1. Navigate through checkout without valid required information or a valid order flow.
  2. Attempt to reach the completion page.
- **Expected result:** A confirmation message is displayed only after a valid checkout is completed.
- **Example actual result:** The confirmation page is displayed despite an incomplete checkout.
- **Evidence:** Not attached – hypothetical example.

---

## How to turn an example into a real bug report

1. Execute the corresponding test case on the demo application.
2. Reproduce the unexpected behavior at least once.
3. Record exact steps, test data, browser, OS, and date.
4. Capture a screenshot or short recording without exposing personal data.
5. Update the report with the observed actual result.
6. If the behavior is not reproduced, keep the report labelled as an example or mark it **Not Reproducible**; do not present it as a confirmed defect.
