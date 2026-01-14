package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By signInLink = By.cssSelector("li a[href='/login']"); // chặt hơn

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public LoginPage goToLogin() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(signInLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        el.click();
        return new LoginPage(driver, wait);
    }

    public boolean isLoggedIn() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(signInLink));
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

}
