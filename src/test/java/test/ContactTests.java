package test;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ContactPage;
import page.DashboardPage;
import page.LoginPage;
import util.RandomDataGenerator;

public class ContactTests extends BaseTest {

    String contactFirst = "Priya";
    String contactLast = "Sharma";

    String email = "cdkarvendhan@gmail.com";
    String password = "ValidPass123";

    @Test(priority = 1)
    public void testAddContact() {
        test = extent.createTest("Add Contact Test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        test.pass("Logged in successfully");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAddContact();
        test.pass("Navigated to Add Contact");

        ContactPage contactPage = new ContactPage(driver);
        contactPage.enterContactDetails(contactFirst, contactLast, "9750117903", email,
                "Indra Nagar", "Erode", "Tamilnadu", "638402", "India");
        test.pass("Contact details entered");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast));
        test.pass("Contact displayed in list");
    }

    @Test(priority = 2)
    public void testEditContact() {
        test = extent.createTest("Edit Contact Test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        test.pass("Logged in successfully");

        ContactPage contactPage = new ContactPage(driver);
        String updatedEmail = RandomDataGenerator.generateRandomEmail();
        String updatedPhone = "9876543210";

        contactPage.editContact(contactFirst, contactLast, updatedEmail, updatedPhone);
        test.pass("Edited contact with new phone and email");

        Assert.assertTrue(contactPage.isContactDisplayed(contactFirst, contactLast));
        test.pass("Edited contact still visible");
    }

    @Test(priority = 3)
    public void testDeleteContact() {
        test = extent.createTest("Delete Contact Test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        test.pass("Logged in successfully");

        ContactPage contactPage = new ContactPage(driver);
        contactPage.deleteContact(contactFirst, contactLast);
        test.pass("Contact deleted");

        Assert.assertFalse(contactPage.isContactDisplayed(contactFirst, contactLast));
        test.pass("Verified contact is removed from list");
    }
}