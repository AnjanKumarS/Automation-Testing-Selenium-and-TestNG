package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.Reporter;
import pages.LoginPage;
import pages.DashboardPage;

public class DashboardTest extends base.BaseTest {

    @Test(groups = {"dashboard"}, description = "TC006: Access dashboard after login")
    public void testAccessDashboardAfterLogin() {
        Reporter.log("🔷 STARTING TEST: testAccessDashboardAfterLogin", true);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        Reporter.log("Entered email", true);
        loginPage.enterPassword("Anjan@2310");
        Reporter.log("Entered password", true);
        loginPage.clickLoginButton();
        Reporter.log("Clicked login button", true);
        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Dashboard header should be displayed.");
        Reporter.log("Assertion passed: Dashboard header displayed", true);
        Reporter.log("🔶 FINISHED TEST: testAccessDashboardAfterLogin", true);
    }

    @Test(groups = {"dashboard"}, description = "TC007: Verify dashboard widgets loaded")
    public void testVerifyDashboardWidgetsLoaded() {
        Reporter.log("🔷 STARTING TEST: testVerifyDashboardWidgetsLoaded", true);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        Reporter.log("Entered email", true);
        loginPage.enterPassword("Anjan@2310");
        Reporter.log("Entered password", true);
        loginPage.clickLoginButton();
        Reporter.log("Clicked login button", true);
        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Dashboard should be loaded after login.");
        Reporter.log("Assertion passed: Dashboard loaded after login", true);
        Assert.assertTrue(
            driver.getPageSource().contains("Expenses") ||
            driver.getPageSource().contains("Budgets") ||
            driver.getPageSource().contains("Bills") ||
            driver.getPageSource().contains("Investments"),
            "Dashboard should contain navigation links to major sections."
        );
        Reporter.log("Assertion passed: Dashboard contains navigation links", true);
        Reporter.log("🔶 FINISHED TEST: testVerifyDashboardWidgetsLoaded", true);
    }
} 