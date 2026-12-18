package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class MethodDependency {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void loginTest() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Logged in!");

        //Assert.assertTrue(false);
    }

    @Test(dependsOnMethods = {"loginTest"})
    public void verifyProductsTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='Products']")
                )
        );
        Assert.assertTrue(productTitle.isDisplayed());
        System.out.println("Products page displayed!");

        //Assert.assertTrue(false);
    }

    @Test(dependsOnMethods = {"verifyProductsTest"})
    public void addToCartTest() {
        WebElement addButton = driver.findElement(
                By.xpath("//div[@class='inventory_item'][1]//button[text()='Add to cart']")
        );
        addButton.click();
        System.out.println("Add to cart button clicked for BackPack!");

        Assert.assertEquals(
                driver.findElement(
                        By.xpath("//div[@class='inventory_item'][1]//button")
                ).getText(),
                "Remove"
        );
    }

    @Test(dependsOnMethods = {"addToCartTest"})
    public void verifyCartTest() {
        driver.findElement(By.id("shopping_cart_container")).click();
        WebElement product = driver.findElement(By.xpath("//div[contains(text(), 'Sauce Labs Backpack')]"));
        Assert.assertTrue(
                product.isDisplayed(),
                "Sauce Labs Backpack is not displayed in the cart!"
        );
        System.out.println("Product added!");
    }

}
