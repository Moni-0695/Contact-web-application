package test;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ContactPage;
import page.DashboardPage;
import page.LoginPage;
import page.SignupPage;
import util.RandomDataGenerator;

public class DeleteContactTest extends BaseTest {

    @Test(priority = 1)
    public void testDeleteContactSuccessfully() {
        // Step 1: Signup and login
        String userFirst = RandomDataGenerator.generateRandomName();
        String userLast = RandomDataGenerator.generateRandomName();
        String userEmail = RandomDataGenerator.generateRandomEmail();
        String password = "ValidPass123";

        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();
        signupPage.submitSignupDetails(userFirst, userLast, userEmail, password);
        signupPage.submitForm();

        // Step 2: Go to Add Contact page
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);

        String contactFirst = "DeleteMe";
        String contactLast = "Now";

        contactPage.enterContactDetails(contactFirst, contactLast, "9876543210",
                RandomDataGenerator.generateRandomEmail(), "Street", "City", "State", "12345", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not added.");

        // Step 3: Delete contact
        contactPage.deleteContact(contactFirst, contactLast);

        // Step 4: Validate it's gone
        Assert.assertFalse(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not deleted.");
    }

    @Test(priority = 2)
    public void testDeleteSameContactTwiceShouldFailGracefully() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);

        String contactFirst = "DeleteTwice";
        String contactLast = "Case";

        contactPage.enterContactDetails(contactFirst, contactLast, "9999999999",
                RandomDataGenerator.generateRandomEmail(), "Addr", "City", "State", "22222", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not added for deletion test.");

        // Delete once
        contactPage.deleteContact(contactFirst, contactLast);

        // Delete again - should not throw error, just silently pass
        contactPage.deleteContact(contactFirst, contactLast);

        Assert.assertFalse(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact still visible after double deletion.");
    }

    @Test(priority = 3)
    public void testDeletedContactStaysDeletedAfterRefresh() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();

        ContactPage contactPage = new ContactPage(driver);

        String contactFirst = "RefreshTest";
        String contactLast = "Gone";

        contactPage.enterContactDetails(contactFirst, contactLast, "1231231234",
                RandomDataGenerator.generateRandomEmail(), "Road", "City", "State", "33333", "Country");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast), "Contact not added for refresh test.");

        contactPage.deleteContact(contactFirst, contactLast);

        // Refresh the browser
        driver.navigate().refresh();

        // Validate it doesn't show again
        Assert.assertFalse(contactPage.isContactDisplayed(contactFirst, contactLast), "Deleted contact reappeared after refresh.");
    }
}