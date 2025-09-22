package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class CustomerTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://testffc.nimapinfotech.com/");
    }

    @Test
    public void testMyCustomersButton() {
        // Wait for My Customers button in sidebar to be visible
        WebElement myCustomersButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'My Customers')]")
        ));

        // Scroll into view in case sidebar is partially hidden
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", myCustomersButton);

        // Click the button
        myCustomersButton.click();
        System.out.println("My Customers button clicked successfully.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
