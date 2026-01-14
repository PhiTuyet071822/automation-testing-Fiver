# Selenium Automation - CyberSoft Demo4

## Tech Stack
- Java 21
- Selenium 4
- TestNG
- Maven
- Design Pattern: Page Object Model (POM)

## Target Website
- https://demo4.cybersoft.edu.vn/

## Test Strategy

### Scope
This project focuses on automating the Login functionality of the CyberSoft Demo website.

### Test Types
- Functional UI testing
- Negative testing
- Basic validation testing

### Test Scenarios Covered
1. Login success with valid credentials
    - Verify that the user is logged in successfully
    - Assert that the "Sign in" link is no longer visible

2. Login failure with invalid password
    - Verify that an error toast message is displayed
    - Assert the exact error message content

3. Login failure with empty credentials
    - Verify that the login form is not submitted
    - Assert that the user remains on the login page

4. Login failure with invalid email format
    - Verify frontend validation behavior
    - Assert that the user remains on the login page

### Assertions Strategy
- `assertTrue` is used for condition-based verification (URL change, element visibility/invisibility)
- `assertEquals` is used for exact text comparison (error toast message)

### Wait Strategy
- Explicit Wait (`WebDriverWait`) is used to handle dynamic elements
- `presenceOfElementLocated` is applied for toast messages
- `invisibilityOfElementLocated` is applied for elements that disappear after successful actions
- No implicit wait is used to avoid conflicts

### Design Pattern
- Page Object Model (POM) is applied
- Page classes contain locators and actions
- Test classes contain assertions and test logic

### Error Handling
- Screenshots are automatically captured when a test fails
- This helps debugging and improves test traceability


## How to Run
### Run by TestNG
- Run `testng.xml`

### Run by Maven
```bash
mvn test
