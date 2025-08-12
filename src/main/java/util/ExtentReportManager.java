package util;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentTest test;

    public static ExtentReports getReporter() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }

    public static void startTest(String testName) {
        test = getReporter().createTest(testName);
    }

    public static void endTest() {
        getReporter().flush();
    }

    public static void logFailureWithScreenshot(WebDriver driver, String methodName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        String screenshotPath = "screenshots/" + methodName + ".png";

        try {
            Files.copy(src.toPath(), Paths.get(screenshotPath)); // ✅ This requires correct imports
            test.fail("Test failed. Screenshot attached.")
                .addScreenCaptureFromPath(screenshotPath);
        } catch (IOException e) {
            test.fail("Screenshot capture failed.");
        }
    }
}