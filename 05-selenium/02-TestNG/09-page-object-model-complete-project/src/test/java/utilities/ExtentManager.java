package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static synchronized ExtentReports getExtentReports() {

        if (extentReports == null) {

            try {
                Path reportDirectory = Path.of("reports");
                Files.createDirectories(reportDirectory);
                String reportPath = reportDirectory
                        .resolve("ExtentReport.html")
                        .toString();

                ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

                sparkReporter.config().setDocumentTitle("Automation Test Report");
                sparkReporter.config().setReportName("Automation Execution Results");

                extentReports = new ExtentReports();
                extentReports.attachReporter(sparkReporter);

                extentReports.setSystemInfo("Project", "Automation Exercise");
                extentReports.setSystemInfo("Framework", "Selenium + TestNG");
                extentReports.setSystemInfo("Language", "Java");

            } catch (Exception e) {
                throw new RuntimeException(
                        "Failed to initialize ExtentReports", e);
            }
        }

        return extentReports;
    }

    public static void setExtentTest(ExtentTest test) {
        extentTest.set(test);
    }

    public static ExtentTest getExtentTest() {
        return extentTest.get();
    }

    public static void unloadExtentTest() {
        extentTest.remove();
    }
}
