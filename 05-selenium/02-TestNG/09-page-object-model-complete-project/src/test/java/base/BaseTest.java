package base;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utilities.DriverManager;
import utilities.ExtentManager;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser, Method testMethod) {

        ExtentTest test = ExtentManager.getExtentReports()
                .createTest(testMethod.getName());
        ExtentManager.setExtentTest(test);

        test.assignAuthor("Nagu Chavala");
        test.assignCategory(getClass().getName());
        test.assignDevice(browser);

        DriverManager.initializeDriver(browser);
        driver = DriverManager.getDriver();

        driver.get("https://automationexercise.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
