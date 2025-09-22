package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Use placeholder to locate inputs
    private By emailOrMobileField = By.xpath("//input[@placeholder='Email Id / Mobile No']");
    private By passwordField = By.xpath("//input[@placeholder='Password']");
    private By signInBtn = By.xpath("//button[text()='Sign In']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void login(String emailOrMobile, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailOrMobileField)).sendKeys(emailOrMobile);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();
    }
}
