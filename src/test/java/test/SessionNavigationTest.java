package test;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.DashboardPage;
import page.LoginPage;
import page.SignupPage;
import util.RandomDataGenerator;

public class SessionNavigationTest extends BaseTest {

    @Test(priority = 1)
    public void testLogoutRedirectsToLogin() {
        String first = RandomDataGenerator.generateRandomName();
        String last = RandomDataGenerator.generateRandomName();
        String email = RandomDataGenerator.generateRandomEmail();
        String password = "ValidPass123";

        // Signup and login
        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();
        signupPage.submitSignupDetails(first, last, email, password);
        signupPage.submitForm();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.logout();

        // Assert: Redirected to login page after logout
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "User not redirected to login after logout.");
    }

    @Test(priority = 2)
    public void testAccessWithoutLoginRedirectsToLogin() {
        driver.get("https://thinking-tester-contact-list.herokuapp.com/contactList");

        // Should be redirected to login if not authenticated
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Unauthenticated access to contactList is not blocked.");
    }

    @Test(priority = 3)
    public void testSessionPersistenceAfterRefresh() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("cdkarvendhan@gmail.com", "ValidPass123");

        // Refresh the contact list page
        driver.navigate().refresh();

        // Assert still on contact list page (not redirected)
        Assert.assertTrue(driver.getCurrentUrl().contains("contactList"), "Session lost after refresh.");
    }
}