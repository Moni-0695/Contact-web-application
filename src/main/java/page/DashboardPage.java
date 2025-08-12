package page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

    private WebDriver driver;

    private By addContactButton = By.id("add-contact");
    private By logoutButton = By.id("logout");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardVisible() {
        return driver.getCurrentUrl().contains("/contactList");
    }

    public void clickAddContact() {
        driver.findElement(addContactButton).click();
    }

    public void logout() {
        driver.findElement(logoutButton).click();
    }
}