package tests;

import com.sun.security.jgss.GSSUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class AssertionsPractice {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void hardAssertions() {

        String title = driver.getTitle();
        Assert.assertEquals(title, "The Internet", "Hard Assertion: Title verification failed!");
        System.out.println("Hard Assertion: Title verified successfully!");

        boolean displayed = driver
                .findElement(By.xpath("//h2[normalize-space()='Available Examples']"))
                .isDisplayed();
        Assert.assertTrue(displayed);
        System.out.println("Hard Assertion: Element Displayed!");

        Assert.assertFalse(true, "Hard Assertion: Failed Intentionally!");

        System.out.println("Hard Assertion: Next statements...");
        System.out.println("Hard Assertion: Failed intentionally...");
    }

    @Test
    public void softAssertions() {
        SoftAssert soft = new SoftAssert();

        String title = driver.getTitle();
        soft.assertEquals(title, "The Internet", "Soft Assertion: Title nor march!");
        System.out.println("Soft Assertion: Title verified successfully!");

        boolean displayed = driver
                .findElement(By.xpath("//h2[normalize-space()='Available Examples']"))
                .isDisplayed();

        soft.assertTrue(displayed);
        System.out.println("Soft Assertion: Element Displayed!");

        soft.assertFalse(true, "Soft Assertion: Failed Intentionally!");
        System.out.println("Soft Assertion: Next statements...");
        System.out.println("Soft Assertion: Failed intentionally...");

        soft.assertAll();
    }
}
