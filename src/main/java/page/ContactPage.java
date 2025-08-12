package page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import util.WaitUtil;

import java.util.List;
import org.openqa.selenium.NoSuchElementException;

public class ContactPage {
    private WebDriver driver;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By phone = By.id("phone");
    private By email = By.id("email");
    private By street = By.id("street1");
    private By city = By.id("city");
    private By state = By.id("stateProvince");
    private By zip = By.id("postalCode");
    private By country = By.id("country");
    private By submitBtn = By.cssSelector("button[type='submit']");
    private By contactCards = By.className("contact-entry");
    private By errorMessages = By.className("errorMessage");

    public void enterContactDetails(String fName, String lName, String phoneNumber, String emailAddr,
                                    String streetAddr, String cityName, String stateName, String zipCode, String countryName) {
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(phone).clear();
        driver.findElement(phone).sendKeys(phoneNumber);
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(emailAddr);
        driver.findElement(street).clear();
        driver.findElement(street).sendKeys(streetAddr);
        driver.findElement(city).clear();
        driver.findElement(city).sendKeys(cityName);
        driver.findElement(state).clear();
        driver.findElement(state).sendKeys(stateName);
        driver.findElement(zip).clear();
        driver.findElement(zip).sendKeys(zipCode);
        driver.findElement(country).clear();
        driver.findElement(country).sendKeys(countryName);

        driver.findElement(submitBtn).click();
    }

    public boolean isContactDisplayed(String fName, String lName) {
        List<WebElement> contacts = driver.findElements(contactCards);
        for (WebElement contact : contacts) {
            if (contact.getText().contains(fName) && contact.getText().contains(lName)) {
                return true;
            }
        }
        return false;
    }

    public void deleteContact(String fName, String lName) {
        List<WebElement> contacts = driver.findElements(contactCards);
        for (WebElement contact : contacts) {
            if (contact.getText().contains(fName) && contact.getText().contains(lName)) {
                contact.findElement(By.cssSelector("button[title='Delete']")).click();
                break;
            }
        }
    }

    public boolean isFieldErrorDisplayed(String expectedMessage) {
        List<WebElement> errors = driver.findElements(errorMessages);
        for (WebElement e : errors) {
            if (e.getText().trim().equalsIgnoreCase(expectedMessage.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean isPhoneFieldRestricted() {
        WebElement phoneField = driver.findElement(phone);
        phoneField.clear();
        phoneField.sendKeys("abc123");
        String value = phoneField.getAttribute("value");
        return value.matches("\\d+");  // Only digits
    }

    public String getDuplicateContactError() {
        try {
            return driver.findElement(errorMessages).getText();
        } catch (NoSuchElementException e) {
            return "";
        }
    }

    public boolean isFormCleared() {
        return driver.findElement(firstName).getAttribute("value").isEmpty()
            && driver.findElement(lastName).getAttribute("value").isEmpty()
            && driver.findElement(phone).getAttribute("value").isEmpty()
            && driver.findElement(email).getAttribute("value").isEmpty()
            && driver.findElement(street).getAttribute("value").isEmpty();
    }
    public void editContact(String originalFirstName, String originalLastName, String newEmail, String newPhone) {
        String xpath = String.format("//td[text()='%s']/following-sibling::td[text()='%s']/following-sibling::td/button[contains(text(),'Edit')]",
                originalFirstName, originalLastName);
        WebElement editButton = WaitUtil.waitForElementToBePresent(driver, By.xpath(xpath), 10);
        editButton.click();

        WaitUtil.waitForElementVisible(driver, By.id("email"), 10);

        WebElement emailField = driver.findElement(By.id("email"));
        WebElement phoneField = driver.findElement(By.id("phone"));

        emailField.clear();
        emailField.sendKeys(newEmail);

        phoneField.clear();
        phoneField.sendKeys(newPhone);

        WebElement submitButton = driver.findElement(By.xpath("//button[text()='Submit']"));
        submitButton.click();

        // ✅ Wait until redirected to contactList
        WaitUtil.waitForUrlContains(driver, "contactList", 10);  // This will avoid blank page issue
    }
}