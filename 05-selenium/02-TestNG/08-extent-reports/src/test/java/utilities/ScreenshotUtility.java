package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtility {

    public static String captureScreenshot(WebDriver driver, String testName) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        String fileName = testName + "_" + System.currentTimeMillis() + ".png";

        Path destination = Paths.get("reports", "screenshots", fileName);

        Files.createDirectories(destination.getParent());

        Files.copy(
                source.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );

        return Paths.get("screenshots", fileName).toString().replace("\\", "/");
    }
}
