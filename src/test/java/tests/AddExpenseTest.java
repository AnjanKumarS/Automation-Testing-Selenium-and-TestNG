package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.Reporter;
import pages.LoginPage;
import pages.DashboardPage;
import pages.ExpensePage;

public class AddExpenseTest extends base.BaseTest {

    @Test(groups = {"expense"}, description = "TC008: Add new expense")
    public void testAddNewExpense() {
        Reporter.log("🔷 STARTING TEST: testAddNewExpense", true);
        driver.get("http://127.0.0.1:5002/auth/login");
        Reporter.log("Navigated to login page", true);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        Reporter.log("Entered email", true);
        loginPage.enterPassword("Anjan@2310");
        Reporter.log("Entered password", true);
        loginPage.clickLoginButton();
        Reporter.log("Clicked login button", true);
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToExpenses();
        Reporter.log("Navigated to Expenses page", true);
        ExpensePage expensePage = new ExpensePage(driver);
        try {
            expensePage.clickAddExpenseButton();
            Reporter.log("Clicked Add Expense button", true);
        } catch (Exception e) {
            Reporter.log("Failed to click Add Expense Button. Page source: " + driver.getPageSource(), true);
            throw e;
        }
        Assert.assertTrue(expensePage.isExpensesHeaderDisplayed(), "Expenses header should be displayed");
        Reporter.log("Assertion passed: Expenses header displayed", true);
        expensePage.closeAddExpenseModalIfOpen();
        Reporter.log("Closed Add Expense modal if open", true);
        expensePage.clickAddExpenseButton();
        Reporter.log("Clicked Add Expense button again", true);
        expensePage.waitForAddExpenseModal();
        Reporter.log("Waited for Add Expense modal", true);
        expensePage.enterExpenseDetails("16-07-2025", "Food", "Test Expense", "100.00");
        Reporter.log("Entered expense details", true);
        expensePage.clickSaveExpenseButton();
        Reporter.log("Clicked Save Expense button", true);
        String actualDescription = expensePage.getLastExpenseDescription();
        String actualAmount = expensePage.getLastExpenseAmount().replaceAll("[^\\d.]", "");
        Reporter.log("Fetched last expense description and amount", true);
        Assert.assertEquals(actualDescription, "Test Expense", "Expense description should match.");
        Assert.assertEquals(actualAmount, "100.00", "Expense amount should match.");
        Reporter.log("Assertion passed: Expense description and amount match", true);
        Reporter.log("🔶 FINISHED TEST: testAddNewExpense", true);
    }

    @Test(groups = {"expense"}, description = "TC009: Add invalid expense (empty fields)")
    public void testAddInvalidExpense() {
        Reporter.log("🔷 STARTING TEST: testAddInvalidExpense", true);
        driver.get("http://127.0.0.1:5002/auth/login");
        Reporter.log("Navigated to login page", true);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        Reporter.log("Entered email", true);
        loginPage.enterPassword("Anjan@2310");
        Reporter.log("Entered password", true);
        loginPage.clickLoginButton();
        Reporter.log("Clicked login button", true);
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToExpenses();
        Reporter.log("Navigated to Expenses page", true);
        ExpensePage expensePage = new ExpensePage(driver);
        expensePage.clickAddExpenseButton();
        Reporter.log("Clicked Add Expense button", true);
        expensePage.waitForAddExpenseModal();
        Reporter.log("Waited for Add Expense modal", true);
        expensePage.clickSaveExpenseButton();
        Reporter.log("Clicked Save Expense button with empty fields", true);
        boolean stillOnPage = expensePage.isExpensesHeaderDisplayed() || expensePage.getPageTitle().toLowerCase().contains("expense");
        Assert.assertTrue(stillOnPage, "Should stay on the same page after invalid submission");
        Reporter.log("Assertion passed: Stayed on page after invalid submission", true);
        Reporter.log("🔶 FINISHED TEST: testAddInvalidExpense", true);
    }
}
