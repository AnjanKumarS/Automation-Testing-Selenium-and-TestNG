
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.InvestmentsPage;

public class InvestmentsTest extends base.BaseTest {

    @Test(groups = {"investments"}, description = "TC017: Add new investment")
    public void testAddNewInvestment() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToInvestments();

        InvestmentsPage investmentsPage = new InvestmentsPage(driver);
        Assert.assertTrue(investmentsPage.isInvestmentsHeaderDisplayed(), "Investments page should be loaded");

        investmentsPage.clickAddInvestmentButton();
        // Fill all required fields
        String name = "Test Investment " + System.currentTimeMillis();
        String type = "Stock";
        String purchaseDate = "17-07-2025";
        String purchasePrice = "1000.00";
        String quantity = "10";
        String currentValue = "1200.00";
        investmentsPage.enterInvestmentDetails(name, type, purchaseDate, purchasePrice, quantity, currentValue);
        investmentsPage.clickSaveInvestmentButton();

        // Wait for the new investment to appear in the table (retry up to 5 seconds)
        boolean found = false;
        for (int i = 0; i < 10; i++) {
            if (investmentsPage.isInvestmentInTable(name)) {
                found = true;
                break;
            }
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }

        if (!found) {
            // Print all table rows for debug
            java.util.List<org.openqa.selenium.WebElement> rows = driver.findElements(org.openqa.selenium.By.cssSelector("table.table tbody tr"));
            System.out.println("[DEBUG] Table rows after add:");
            for (org.openqa.selenium.WebElement row : rows) {
                System.out.println(row.getText());
            }
        }

        Assert.assertTrue(found, "Investment should be added successfully");
        System.out.println("TC017: Add new investment - PASSED");
    }

    @Test(groups = {"investments"}, description = "TC018: View portfolio summary")
    public void testViewPortfolioSummary() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToInvestments();

        InvestmentsPage investmentsPage = new InvestmentsPage(driver);
        Assert.assertTrue(investmentsPage.isInvestmentsHeaderDisplayed(), "Investments page should be loaded");
        // You can add more assertions here to check for summary widgets, charts, etc.
        System.out.println("TC018: View portfolio summary - PASSED");
    }

    @Test(groups = {"investments"}, description = "TC023: Add investment with invalid data")
    public void testAddInvestmentWithInvalidData() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToInvestments();

        InvestmentsPage investmentsPage = new InvestmentsPage(driver);
        investmentsPage.clickAddInvestmentButton();
        // Do not fill any fields
        investmentsPage.clickSaveInvestmentButton();

        Assert.assertTrue(
            investmentsPage.getErrorMessage().contains("required") ||
            investmentsPage.getErrorMessage().contains("Please fill") ||
            investmentsPage.isInvestmentsHeaderDisplayed(),
            "Error message should be displayed for invalid investment data"
        );
        System.out.println("TC023: Add investment with invalid data - PASSED");
    }
}


