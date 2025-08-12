package test;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ContactPage;
import page.DashboardPage;
import page.LoginPage;
import util.RandomDataGenerator;

public class UIValidationTest extends BaseTest {

    @Test(priority = 1)
    public void testRequiredFieldsValidation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        contactPage.enterContactDetails("", "", "1234567890", "test@mail.com",
                "Street", "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isFieldErrorDisplayed("First Name is required"), "Missing First Name error not shown.");
        Assert.assertTrue(contactPage.isFieldErrorDisplayed("Last Name is required"), "Missing Last Name error not shown.");
    }

    @Test(priority = 2)
    public void testPhoneFieldRestriction() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        Assert.assertTrue(contactPage.isPhoneFieldRestricted(), "Phone field allows non-numeric input.");
    }

    @Test(priority = 3)
    public void testDuplicateContactValidation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        String fName = "Duplicate";
        String lName = "Test";

        // First entry
        contactPage.enterContactDetails(fName, lName, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");
        Assert.assertTrue(contactPage.isContactDisplayed(fName, lName), "First contact not added.");

        // Second entry (duplicate)
        dashboardPage.clickAddContact();
        contactPage.enterContactDetails(fName, lName, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        String duplicateError = contactPage.getDuplicateContactError();
        Assert.assertTrue(!duplicateError.isEmpty(), "Duplicate contact error not shown.");
    }

    @Test(priority = 4)
    public void testFormResetsAfterAddingContact() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        contactPage.enterContactDetails("Reset", "Form", "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        dashboardPage.clickAddContact();  // Go to add again
        Assert.assertTrue(contactPage.isFormCleared(), "Form did not reset after adding contact.");
    }

    @Test(priority = 5)
    public void testMaxCharacterLimit() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        String longName = "A".repeat(301);
        contactPage.enterContactDetails(longName, longName, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isFieldErrorDisplayed("First Name must be less than 300 characters") ||
                contactPage.isFieldErrorDisplayed("Last Name must be less than 300 characters"),
                "Character limit validation error not shown.");
    }

    @Test(priority = 6)
    public void testUnicodeInAddressField() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);
        String emojiStreet = "123 🌟 星 Avenue";
        contactPage.enterContactDetails("Unicode", "Test", "9876543210",
                RandomDataGenerator.generateRandomEmail(), emojiStreet, "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed("Unicode", "Test"), "Contact with Unicode not added properly.");
    }
}