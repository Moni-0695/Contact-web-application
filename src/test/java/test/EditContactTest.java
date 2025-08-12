package test;
import base.BaseTest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ContactPage;
import page.DashboardPage;
import page.LoginPage;
import page.SignupPage;
import util.RandomDataGenerator;

public class EditContactTest extends BaseTest {

    @Test(priority = 1)
    public void testEditExistingContact() {
        // Signup and login
        String userFirst = RandomDataGenerator.generateRandomName();
        String userLast = RandomDataGenerator.generateRandomName();
        String userEmail = RandomDataGenerator.generateRandomEmail();
        String password = "ValidPass123";

        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();
        signupPage.submitSignupDetails(userFirst, userLast, userEmail, password);
        signupPage.submitForm();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        // Add contact
        ContactPage contactPage = new ContactPage(driver);
        String contactFirst = "EditMe";
        String contactLast = "Now";
        contactPage.enterContactDetails(contactFirst, contactLast, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not added");

        // Edit contact
        String updatedEmail = RandomDataGenerator.generateRandomEmail();
        String updatedPhone = "9998887776";

        contactPage.editContact(contactFirst, contactLast, updatedEmail, updatedPhone);

        // Verify contact still visible after edit (basic check)
        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast),
                "Edited contact is not visible in the list.");
    }

    @Test(priority = 2)
    public void testEditContactCancelNavigation() {
        // Login using known user
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        String contactFirst = "CancelEdit";
        String contactLast = "Test";
        contactPage.enterContactDetails(contactFirst, contactLast, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not added");

        // Click Edit, then simulate Cancel by navigating back
        contactPage.editContact(contactFirst, contactLast, "temp@example.com", "1112223333");
        driver.navigate().back();  // Simulate cancel

        // Ensure we are still logged in and on contact list
        Assert.assertTrue(driver.getCurrentUrl().contains("contactList"), "Cancel edit navigation failed.");
    }

    @Test(priority = 3)
    public void testEditValidationWithBlankLastName() {
        // Login with known user
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        String contactFirst = "Blank";
        String contactLast = "Last";
        contactPage.enterContactDetails(contactFirst, contactLast, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not added");

        // Click edit and clear last name
        String xpath = String.format("//td[text()='%s']/following-sibling::td[text()='%s']/following-sibling::td/button[contains(text(),'Edit')]",
                contactFirst, contactLast);
        driver.findElement(By.xpath(xpath)).click();

        // Clear last name
        driver.findElement(By.id("lastName")).clear();
        driver.findElement(By.xpath("//button[text()='Submit']")).click();

        // Validate error
        Assert.assertTrue(contactPage.isFieldErrorDisplayed("lastName"),
                "Validation error for blank last name not shown during edit.");
    }
}