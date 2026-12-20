package tests;

import com.aventstack.extentreports.Status;
import listeners.MyTestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.DriverManager;
import utilities.ExtentManager;

import java.time.Duration;

@Listeners(MyTestListener.class)
public class ProductsTest extends BaseTest {

    @Test
    public void addCartTest() {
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
        ExtentManager.getTest().log(Status.PASS, "Logged in successfully!");


        WebElement backpackButton =
                driver.findElement(
                        By.xpath("(//div[@class = 'inventory_item_description'])[1]//button")
                );
        WebElement bikeLightButton =
                driver.findElement(
                        By.xpath("(//div[@class = 'inventory_item_description'])[2]//button")
                );

        backpackButton.click();
        ExtentManager.getTest().info("Clicked on 'Add to cart' button for Backpack product");
        WebElement updatedBackpackButton =
                driver.findElement(
                        By.xpath("(//div[@class = 'inventory_item_description'])[1]//button")
                );
        Assert.assertEquals(
                updatedBackpackButton.getText(), "Remove"
        );
        ExtentManager.getTest().info("Button text changed from 'Add to cart' to 'Remove' for Backpack product");

        bikeLightButton.click();
        ExtentManager.getTest().info("Clicked on 'Add to cart' button for Bike Light Product.");
        WebElement updatedBikeLightButton =
                driver.findElement(
                        By.xpath("(//div[@class = 'inventory_item_description'])[2]//button")
                );
        Assert.assertEquals(
                updatedBikeLightButton.getText(), "Remove"
        );
        ExtentManager.getTest().info("Button text changed from 'Add to cart' to 'Remove' for Bike Light product");
    }
}
