package util;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            // ✅ Your actual path here
            System.setProperty("webdriver.chrome.driver", 
                "\"D:\\Java Program\\ContactManagementSystem\\chromedriver-win64\\chromedriver.exe\"");

            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}