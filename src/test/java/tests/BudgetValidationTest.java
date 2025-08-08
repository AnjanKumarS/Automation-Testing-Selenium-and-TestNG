package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.BudgetPage;
import org.openqa.selenium.WebElement;

public class BudgetValidationTest extends base.BaseTest {

    @Test(groups = {"budget"}, description = "TC011: Add new budget")
    public void testAddNewBudget() throws InterruptedException {
        driver.get("http://127.0.0.1:5002/auth/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToBudgets();

        BudgetPage budgetPage = new BudgetPage(driver);
        Assert.assertTrue(budgetPage.isBudgetsHeaderDisplayed(), "Budgets page should be loaded");

        String category = "Shopping";
        String amount   = "1000.00";
        String start    = "16-06-2025";
        String end      = "16-07-2025";

        // Convert input dates to table format for assertion
        java.text.SimpleDateFormat inputFormat = new java.text.SimpleDateFormat("dd-MM-yyyy");
        java.text.SimpleDateFormat tableFormat = new java.text.SimpleDateFormat("yyyy-MM-dd");
        String startForTable = start;
        String endForTable = end;
        try {
            java.util.Date startDateObj = inputFormat.parse(start);
            java.util.Date endDateObj = inputFormat.parse(end);
            startForTable = tableFormat.format(startDateObj);
            endForTable = tableFormat.format(endDateObj);
        } catch (java.text.ParseException e) {
            throw new RuntimeException("Date parsing failed", e);
        }

        budgetPage.clickSetBudgetButton();
        budgetPage.waitForBudgetModal();
        budgetPage.selectCategory(category);
        budgetPage.enterBudgetAmount(amount);
        budgetPage.enterStartDate(start);
        budgetPage.enterEndDate(end);
        budgetPage.waitForSaveBudgetButton();
        budgetPage.clickSaveBudgetButton();

        // Wait for the new row to appear
        boolean isPresent = false;
        for (int i = 0; i < 10; i++) {
            if (budgetPage.isBudgetPresentInTable(category, amount, startForTable, endForTable)) {
                isPresent = true;
                break;
            }
            Thread.sleep(500);
        }
        if (!isPresent) {
            System.out.println("[DEBUG] Table rows after SAVE:");
            java.util.List<WebElement> rows = driver.findElements(org.openqa.selenium.By.cssSelector("table.table tbody tr"));
            for (WebElement row : rows) {
                System.out.println(row.getText());
            }
        }
        Assert.assertTrue(isPresent, "Budget should be present in the table");
        System.out.println("TC011: Add new budget - PASSED");
    }

    @Test(groups = {"budget"}, description = "TC012: Add invalid budget (empty fields)")
    public void testAddInvalidBudget() throws InterruptedException {
        driver.get("http://127.0.0.1:5002/auth/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToBudgets();

        BudgetPage budgetPage = new BudgetPage(driver);
        Assert.assertTrue(budgetPage.isBudgetsHeaderDisplayed(), "Budgets page should be loaded");

        budgetPage.clickSetBudgetButton();
        budgetPage.waitForBudgetModal();
        // Do not fill any fields
        budgetPage.waitForSaveBudgetButton();
        budgetPage.clickSaveBudgetButton();

        // Should remain on the budgets page with validation
        Assert.assertTrue(
            budgetPage.isBudgetsHeaderDisplayed() ||
            budgetPage.getPageTitle().toLowerCase().contains("budget"),
            "Should remain on the budgets page with validation."
        );
        System.out.println("TC012: Add invalid budget (empty fields) - PASSED");
    }
}
