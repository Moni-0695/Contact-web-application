package test;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class LoginTest extends BaseTest {

    private final String validEmail = "cdkarvendhan@gmail.com";
    private final String validPassword = "ValidPass123";
    private final String invalidPassword = "WrongPass123";

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.login(validEmail, validPassword);

        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed with valid credentials.");
    }

    @Test(priority = 2)
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.login(validEmail, invalidPassword);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not shown for invalid password.");
        Assert.assertEquals(loginPage.getErrorMessage(), "Incorrect username or password", "Incorrect error message.");
    }

    @Test(priority = 3)
    public void testEmptyFieldsLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.login("", "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not shown for empty login fields.");
    }

    @Test(priority = 4)
    public void testInvalidEmailFormatLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.login("invalidemail@", validPassword);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error not shown for invalid email format.");
    }
}