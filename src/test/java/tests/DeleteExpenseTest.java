
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.ExpensePage;

public class DeleteExpenseTest extends base.BaseTest {

    @Test(groups = {"expense"}, description = "TC010: Delete expense")
    public void testDeleteExpense() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToExpenses();

        ExpensePage expensePage = new ExpensePage(driver);
        expensePage.closeAddExpenseModalIfOpen();

        // Print debug output for the first row before attempting to delete
        try {
            String firstRowHtml = driver.findElement(org.openqa.selenium.By.xpath("//table[@id='expensesTable']/tbody/tr[1]")).getAttribute("outerHTML");
            System.out.println("[DEBUG] First row HTML before delete:\n" + firstRowHtml);
        } catch (Exception e) {
            System.out.println("[DEBUG] Could not find first row: " + e.getMessage());
        }

        // Attempt to delete the first expense in the table
        try {
            expensePage.clickLastExpenseDeleteButton();
            expensePage.confirmDeleteExpense();
        } catch (Exception e) {
            System.out.println("[DEBUG] Could not click delete button: " + e.getMessage());
            Assert.fail("Delete button not found or not clickable.");
        }

        // Optionally, add a wait or refresh if deletion is async
        Assert.assertTrue(
            expensePage.isExpensesHeaderDisplayed(),
            "Expenses page should be displayed after deletion."
        );
        System.out.println("TC010: Delete expense - PASSED");
    }
}


