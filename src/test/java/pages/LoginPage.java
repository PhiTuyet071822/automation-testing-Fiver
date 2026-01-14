package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton = By.cssSelector("button.login[type='submit']");
    private By registerLink = By.cssSelector("a.text_register");
    private By errorMessage = By.xpath(
            "//*[contains(text(),'Email hoặc mật khẩu không đúng')]"
    );


    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput))
                .sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        var btn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        btn.click();

    }

    public boolean isRegisterLinkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(registerLink))
                .isDisplayed();
    }

    public String getErrorMessage() {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(errorMessage)
        ).getText();
    }

    public String tryGetErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "(no error toast found)";
        }
    }


}
