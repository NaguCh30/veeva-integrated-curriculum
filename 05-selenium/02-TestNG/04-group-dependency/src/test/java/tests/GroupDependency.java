package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class GroupDependency {

    WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void initializeBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1, groups = {"authentication"})
    public void loginTest() {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        System.out.println("\nEntered username: 'standard_user'");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        System.out.println("Entered password: 'secret_sauce'");

        driver.findElement(By.id("login-button")).click();
        System.out.println("Clicked on login button.");
    }

    @Test(
            priority = 2,
            groups = {"authentication"},
            dependsOnMethods = {"loginTest"}
    )
    public void verifyLoginTest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productsPage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='Products']")
                )
        );

        Assert.assertTrue(productsPage.isDisplayed(), "Products page not displayed!");

        System.out.println("\nLogged in!");
    }

    @Test(
            priority = 3,
            dependsOnGroups = {"authentication"},
            groups = {"shopping"}
    )
    public void addProductTest() {

        WebElement addButton = driver.findElement(
                By.xpath("//div[@class='inventory_item'][1]//button[text()='Add to cart']")
        );
        addButton.click();
        System.out.println("\nClicked on add button!");

        Assert.assertEquals(
                driver.findElement(
                        By.xpath("//div[@class='inventory_item'][1]//button")
                ).getText(),
                "Remove"
        );

        System.out.println("Product added to the cart!");
    }

    @Test(
            priority = 4,
            dependsOnGroups = {"authentication"},
            groups = {"shopping"}
    )
    public void verifyCartTest() {

        driver.findElement(By.id("shopping_cart_container")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[text()='Sauce Labs Backpack']")
                )
        );

        Assert.assertTrue(product.isDisplayed());

        System.out.println("\nCart page verified and contains products!");
    }

    @Test(
            priority = 5,
            dependsOnGroups = {"shopping"},
            groups = {"checkout"}
    )
    public void checkoutTest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement checkoutButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("checkout")
                )
        );
        checkoutButton.click();
        System.out.println("\nClicked on checkout button!");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='checkout_info']")
                )
        );

        driver.findElement(By.id("first-name")).sendKeys("Nagu");
        System.out.println("Entered first name: 'Nagu'");

        driver.findElement(By.id("last-name")).sendKeys("Chavala");
        System.out.println("Entered last name: 'Chavala'");

        driver.findElement(By.id("postal-code")).sendKeys("534101");
        System.out.println("Entered postal code: '534101'");

        driver.findElement(By.id("continue")).click();
        System.out.println("Clicked on continue button!");

        WebElement finishButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("finish")
                )
        );

        finishButton.click();
        System.out.println("Clicked on finish button!");

        WebElement thankyou = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[text()='Thank you for your order!']")
                )
        );

        Assert.assertEquals(
                thankyou.getText(),
                "Thank you for your order!",
                "Order text does not matched."
        );

        System.out.println("Checkout process completed!");
    }
}
