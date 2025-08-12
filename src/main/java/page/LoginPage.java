package page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import util.Constants;
import util.WaitUtil;

public class LoginPage {

    private WebDriver driver;

    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By errorMessage = By.className("error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToLoginPage() {
        driver.get(Constants.LOGIN_URL);
    }

    public void login(String email, String password) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        WaitUtil.waitForElementClickable(driver, loginButton, 10); // 

        driver.findElement(loginButton).click(); // 
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMessage).size() > 0;
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isAtLoginPage() {
        return driver.getCurrentUrl().contains("login");
    }

    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("contactList");
    }
}