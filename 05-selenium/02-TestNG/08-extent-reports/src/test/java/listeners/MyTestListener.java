package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.DriverManager;
import utilities.ExtentManager;
import utilities.ScreenshotUtility;

import java.io.IOException;

public class MyTestListener implements ITestListener, ISuiteListener {


    // suite methods
    @Override
    public void onStart(ISuite suite)  {
        System.out.println("Suite started: " + suite.getName());
        ExtentManager.initReport();
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("Suite finished: " + suite.getName());
        ExtentManager.flushReport();
    }

    // test methods
    @Override
    public void onTestStart(ITestResult result) {

        ExtentManager.createTest(result.getMethod().getMethodName());
        ExtentManager.getTest().assignAuthor("Nagu Chavala");
        ExtentManager.getTest().assignCategory(result.getTestClass().getName());
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");
        ExtentManager.getTest().assignDevice(browser);

        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentManager.getTest().pass("Test passed");

        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentManager.getTest().fail("Test failed");

        WebDriver driver = DriverManager.getDriver();
        try {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver, result.getMethod().getMethodName());
            ExtentManager.getTest().addScreenCaptureFromPath(screenshotPath);
            ExtentManager.getTest().info("Screenshot captured.");

        } catch (IOException e) {
            ExtentManager.getTest().warning("Screenshot capture failed.");
        }

        System.out.println("Test Failed: " + result.getName());
        ExtentManager.unload();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentManager.getTest().skip("Test Skipped");

        System.out.println("Test Skipped: " + result.getName());
    }
}
