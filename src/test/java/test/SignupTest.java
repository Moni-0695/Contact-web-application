package test;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.SignupPage;
import util.RandomDataGenerator;

public class SignupTest extends BaseTest {

    private final String existingEmail = "cdkarvendhan@gmail.com";
    private final String validPassword = "ValidPass123";

    @Test(priority = 1)
    public void testValidSignup() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();

        String firstName = RandomDataGenerator.generateRandomName();
        String lastName = RandomDataGenerator.generateRandomName();
        String email = RandomDataGenerator.generateRandomEmail();

        signupPage.submitSignupDetails(firstName, lastName, email, validPassword);
        signupPage.submitForm();

        Assert.assertTrue(signupPage.isRedirectedToLogin(),
                "Valid signup failed or did not redirect to login.");
    }

    @Test(priority = 2)
    public void testSignupWithExistingEmail() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();

        signupPage.submitSignupDetails("Test", "User", existingEmail, validPassword);
        signupPage.submitForm();

        String error = signupPage.getErrorMessage();
        Assert.assertTrue(error.contains("exists") || error.contains("error"),
                "Expected error for existing email not shown.");
    }

    @Test(priority = 3)
    public void testSignupWithEmptyFields() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();

        signupPage.submitSignupDetails("", "", "", "");
        signupPage.submitForm();

        Assert.assertTrue(signupPage.getErrorMessage().length() > 0,
                "Expected error for empty signup fields was not shown.");
    }

    @Test(priority = 4)
    public void testSignupWithInvalidEmailFormat() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.goToSignupPage();

        signupPage.submitSignupDetails("Test", "User", "invalid-email", validPassword);
        signupPage.submitForm();

        Assert.assertTrue(signupPage.getErrorMessage().toLowerCase().contains("invalid"),
                "Expected error for invalid email was not shown.");
    }
}