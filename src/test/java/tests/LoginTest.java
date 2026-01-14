package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginSuccess_whenValidCredentials_shouldHideSignInLink() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.goToLogin();

        login.login("nhpt30071999@gmail.com", "071822");

        if (!home.isLoggedIn()) {
            System.out.println("Login did not succeed. Error message: " + login.tryGetErrorMessage());
        }

        wait.until(ExpectedConditions.not(
                ExpectedConditions.urlContains("/login")
        ));
        Assert.assertFalse(driver.getCurrentUrl().contains("/login"),
                "Expected to leave /login page after successful login");

    }



    @Test
    public void loginFail_whenInvalidPassword_shouldShowErrorToast() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.goToLogin();

        login.login("nhpt30071999@gmail.com", "wrong_password");

        Assert.assertTrue(
                login.getErrorMessage() != null && !login.getErrorMessage().isBlank(),
                "Expected an error message when login fails, but message was blank."
        );
    }

    @Test
    public void loginFail_whenEmptyCredentials_shouldStayOnLoginPage() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.goToLogin();

        login.login("", "");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "Expected to stay on login page when credentials are empty"
        );
    }


    @Test
    public void loginFail_whenInvalidEmailFormat_shouldNotLogin() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.goToLogin();

        login.login("abc", "123456");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "Expected to stay on login page for invalid email format"
        );
    }


}
