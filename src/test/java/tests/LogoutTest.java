
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import org.openqa.selenium.By;

public class LogoutTest extends base.BaseTest {

    @Test(groups = {"logout"}, description = "TC005: Logout button test")
    public void testLogout() {
        // Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Dashboard should be loaded after login");

        // Click the user dropdown
        driver.findElement(By.id("userDropdown")).click();
        // Click the Logout link in the dropdown
        driver.findElement(By.linkText("Logout")).click();

        // Assert redirect to login page
        Assert.assertTrue(
            loginPage.getPageTitle().toLowerCase().contains("login") ||
            driver.getCurrentUrl().contains("/auth/login"),
            "Should be on the Login page after logout"
        );
        System.out.println("TC005: Logout button test - PASSED");
    }
}


