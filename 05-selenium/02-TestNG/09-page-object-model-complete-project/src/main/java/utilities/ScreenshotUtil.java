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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    private static final Path SCREENSHOT_DIR = Paths.get("reports", "screenshots");

    public static String captureScreenshot(WebDriver driver, String screenshotName) throws IOException {
        Files.createDirectories(SCREENSHOT_DIR);

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));

        String fileName = screenshotName + "_" + timestamp + ".png";

        File sourceFile = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        Path destination = SCREENSHOT_DIR.resolve(fileName);

        Files.copy(
                sourceFile.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );

        return Path.of("reports")
                .relativize(destination)
                .toString()
                .replace("\\", "/");

    }
}
