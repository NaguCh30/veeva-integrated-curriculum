package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static void initReport() {

        if (extent == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/AutomationReport.html");
            sparkReporter.config().setDocumentTitle("Automation Test Report");
            sparkReporter.config().setReportName("Sample Practice Report");
            sparkReporter.config().setTheme(Theme.DARK);

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "Selenium Extent Reports Practice");
            extent.setSystemInfo("Framework", "Selenium WebDriver");
            extent.setSystemInfo("Tester", "Nagu Chavala");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
    }

    public static ExtentReports getExtentReports() {
        return extent;
    }

    public static void createTest(String testName) {
        extentTest.set(extent.createTest(testName));
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void unload() {
        extentTest.remove();
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
