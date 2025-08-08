package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.CommonMethods;

public class NavigationTest extends base.BaseTest {

    @Test(groups = {"navigation"}, description = "TC019: Navigation bar links to all sections")
    public void testNavigationBarLinks() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        CommonMethods commonMethods = new CommonMethods(driver);

        // Test Expenses link
        dashboardPage.navigateToExpenses();
        Assert.assertTrue(
            commonMethods.getPageTitle().toLowerCase().contains("expenses") ||
            driver.getCurrentUrl().contains("/expenses"),
            "Expenses page title should be displayed."
        );
        driver.navigate().back();

        // Test Budgets link
        dashboardPage.navigateToBudgets();
        Assert.assertTrue(
            commonMethods.getPageTitle().toLowerCase().contains("budgets") ||
            driver.getCurrentUrl().contains("/budgets"),
            "Budgets page title should be displayed."
        );
        driver.navigate().back();

        // Test Bills link
        dashboardPage.navigateToBills();
        Assert.assertTrue(
            commonMethods.getPageTitle().toLowerCase().contains("bills") ||
            driver.getCurrentUrl().contains("/bills"),
            "Bills page title should be displayed."
        );
        driver.navigate().back();

        // Test Investments link
        dashboardPage.navigateToInvestments();
        Assert.assertTrue(
            commonMethods.getPageTitle().toLowerCase().contains("investments") ||
            driver.getCurrentUrl().contains("/investments"),
            "Investments page title should be displayed."
        );
        System.out.println("TC019: Navigation bar links to all sections - PASSED");
    }

    @Test(groups = {"navigation"}, description = "TC020: 404 page not found")
    public void test404PageNotFound() {
        CommonMethods commonMethods = new CommonMethods(driver);
        commonMethods.navigateToUrl("http://127.0.0.1:5002/nonexistentpage");

        Assert.assertTrue(
            driver.getPageSource().contains("404") ||
            driver.getTitle().toLowerCase().contains("not found") ||
            driver.getPageSource().contains("404"),
            "404 page or message should be displayed."
        );
        System.out.println("TC020: 404 page not found - PASSED");
    }
}


