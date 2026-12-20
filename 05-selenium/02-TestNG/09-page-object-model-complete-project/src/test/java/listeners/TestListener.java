package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.DriverManager;
import utilities.ExtentManager;
import utilities.ScreenshotUtil;

public class TestListener implements ISuiteListener, ITestListener {

    @Override
    public void onStart(ISuite suite) {
        System.out.println("Test Suite Started: " + suite.getName());
        ExtentManager.getExtentReports();
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("Test Suite Finished: " + suite.getName());
        ExtentManager.getExtentReports().flush();
    }


    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());

        ExtentTest test = ExtentManager.getExtentTest();

        if (test == null) {
            test = ExtentManager.getExtentReports()
                    .createTest(result.getName());

            ExtentManager.setExtentTest(test);
        }

        test.log(Status.INFO, "Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());

        ExtentManager.getExtentTest()
                .log(Status.PASS, "Test passed successfully");

        ExtentManager.unloadExtentTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
        System.out.println("Failure Reason: " + result.getThrowable());

        ExtentTest test = ExtentManager.getExtentTest();

        // Log failure details
        test.log(Status.FAIL, "Test execution failed");
        test.log(Status.FAIL, result.getThrowable());

        // Capture and attach screenshot
        try {
            if (DriverManager.getDriver() != null) {

                String screenshotPath = ScreenshotUtil.captureScreenshot(
                        DriverManager.getDriver(),
                        result.getName()
                );

                test.addScreenCaptureFromPath(
                        screenshotPath,
                        "Failure Screenshot"
                );

                test.log(Status.INFO, "Screenshot captured successfully");
            }

        } catch (Exception e) {
            test.log(Status.WARNING,
                    "Unable to capture screenshot: " + e.getMessage());
        }

        ExtentManager.unloadExtentTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());

        ExtentTest test = ExtentManager.getExtentTest();

        if (test != null) {
            test.log(Status.SKIP, "Test skipped");

            if (result.getThrowable() != null) {
                test.log(Status.SKIP, result.getThrowable());
            }
        }

        ExtentManager.unloadExtentTest();
    }
}
