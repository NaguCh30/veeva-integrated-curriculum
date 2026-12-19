package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ParameterizationXML {

    WebDriver driver;

    @BeforeTest
    @Parameters({"browser"})
    public void setUp(String browser) {

        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
            System.out.println("\nChrome Browser Launched.");
        } else if (browser.equals("edge")) {
            driver = new EdgeDriver();
            System.out.println("\nEdge Browser Launched.");
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Parameters({"username", "password"})
    public void loginTest(String username, String password) {

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys(username);
        System.out.println("Username entered: " + username);

        driver.findElement(By.id("password")).sendKeys(password);
        System.out.println("Password entered: " + password);

        driver.findElement(By.id("login-button")).click();
        System.out.println("Login Button Clicked!");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement products = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='Products']")
                )
        );
        Assert.assertTrue(products.isDisplayed(), "Login Failed!");
        System.out.println("Login Success!");
    }
}
