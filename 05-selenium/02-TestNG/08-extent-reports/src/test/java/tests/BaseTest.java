package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import utilities.DriverManager;

public class BaseTest {

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(String browser) {
        WebDriver driver;
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
            DriverManager.setDriver(driver);
            driver.manage().window().maximize();
        } else if(browser.equals("edge")) {
            driver = new EdgeDriver();
            DriverManager.setDriver(driver);
            driver.manage().window().maximize();
        }
    }

    @AfterMethod
    public void tearDown() {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            driver.quit();
        }
    }
}
