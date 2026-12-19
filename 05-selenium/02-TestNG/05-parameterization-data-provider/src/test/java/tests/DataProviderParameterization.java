package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProviderParameterization {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        driver.findElement(By.id("user-name")).sendKeys(username);
        System.out.println("\nUsername entered: " + username);

        driver.findElement(By.id("password")).sendKeys(password);
        System.out.println("Password entered: " + password);

        driver.findElement(By.id("login-button")).click();
        System.out.println("Login button clicked.");

        try {
            By productTitle = By.xpath("//span[text()='Products']");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement products =  wait.until(
                    ExpectedConditions.visibilityOfElementLocated(productTitle)
            );

            Assert.assertTrue(products.isDisplayed(), "Login Failed! Products page Not Displayed!");
            System.out.println("Login success!");
        } catch (RuntimeException e) {
            System.out.println("Login Failed!");
            Assert.assertTrue(false);
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"invalid_user", "invalid_password"},
                {"standard_user", "invalid_password"}
        };
    }
}
