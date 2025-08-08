package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import pages.CommonMethods;

public class RegistrationTest extends base.BaseTest {

    @Test(groups = {"registration"}, description = "TC004: Valid registration")
    public void testValidRegistration() {
        CommonMethods commonMethods = new CommonMethods(driver);
        commonMethods.navigateToUrl("http://127.0.0.1:5002/auth/register");

        RegistrationPage registrationPage = new RegistrationPage(driver);
        // Use unique username and email for each test run
        String unique = String.valueOf(System.currentTimeMillis());
        registrationPage.enterUsername("testuser" + unique);
        registrationPage.enterEmail("testuser" + unique + "@example.com");
        registrationPage.enterPassword("Password123!");
        registrationPage.enterConfirmPassword("Password123!");
        registrationPage.clickRegisterButton();

        Assert.assertTrue(
            registrationPage.getSuccessMessage().contains("successfully registered") ||
            registrationPage.getPageTitle().toLowerCase().contains("login"),
            "Registration should be successful and redirect to login or show success message"
        );
        System.out.println("TC004: Valid registration - PASSED");
    }

    @Test(groups = {"registration"}, description = "TC024: Registration with invalid data")
    public void testRegistrationWithInvalidData() {
        CommonMethods commonMethods = new CommonMethods(driver);
        commonMethods.navigateToUrl("http://127.0.0.1:5002/auth/register");

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.enterUsername("");
        registrationPage.enterEmail("");
        registrationPage.enterPassword("");
        registrationPage.enterConfirmPassword("");
        registrationPage.clickRegisterButton();

        Assert.assertTrue(
            registrationPage.getErrorMessage().contains("required") ||
            registrationPage.getErrorMessage().contains("Please fill") ||
            registrationPage.getPageTitle().toLowerCase().contains("register"),
            "Error message should be displayed for invalid registration data"
        );
        System.out.println("TC024: Registration with invalid data - PASSED");
    }
}


