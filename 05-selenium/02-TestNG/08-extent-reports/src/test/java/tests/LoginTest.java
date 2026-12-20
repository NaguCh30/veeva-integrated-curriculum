package tests;

import listeners.MyTestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.DriverManager;
import utilities.ExtentManager;

import java.time.Duration;

@Listeners(MyTestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        WebDriver driver = DriverManager.getDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        ExtentManager.getTest().info("Entered user name: 'standard_user'");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        ExtentManager.getTest().info("Entered password: 'secret_sauce'");

        driver.findElement(By.id("login-button")).click();
        ExtentManager.getTest().info("Login button clicked!");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='Products']")
                )
        );
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLoginTest() {
        WebDriver driver = DriverManager.getDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("wrong user");
        ExtentManager.getTest().info("Entered user name: 'wrong user'");

        driver.findElement(By.id("password")).sendKeys("wrong password");
        ExtentManager.getTest().info("Entered password: 'wrong password'");

        driver.findElement(By.id("login-button")).click();
        ExtentManager.getTest().info("Login button clicked!");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='Products']")
                )
        );
        Assert.assertTrue(true);
    }
}
