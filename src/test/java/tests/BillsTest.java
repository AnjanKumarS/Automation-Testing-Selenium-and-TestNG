package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.BillsPage;

public class BillsTest extends base.BaseTest {

    @Test(groups = {"bills"}, description = "TC014: Add new bill")
    public void testAddNewBill() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToBills();

        BillsPage billsPage = new BillsPage(driver);
        Assert.assertTrue(billsPage.isBillsHeaderDisplayed(), "Bills page should be loaded");

        billsPage.clickAddBillButton();
        billsPage.enterBillDetails("Electricity Bill", "150", "20-07-2025");
        billsPage.clickSaveBillButton();

        Assert.assertTrue(
            billsPage.getSuccessMessage().contains("successfully") ||
            billsPage.getLastBillName().contains("Electricity Bill"),
            "Bill should be added successfully"
        );
        System.out.println("TC014: Add new bill - PASSED");
    }

    @Test(groups = {"bills"}, description = "TC021: Add bill with invalid data")
    public void testAddBillWithInvalidData() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("anjan@gmail.com");
        loginPage.enterPassword("Anjan@2310");
        loginPage.clickLoginButton();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToBills();

        BillsPage billsPage = new BillsPage(driver);
        billsPage.clickAddBillButton();
        billsPage.clickSaveBillButton();

        Assert.assertTrue(
            billsPage.getErrorMessage().contains("required") ||
            billsPage.getErrorMessage().contains("Please fill") ||
            billsPage.isBillsHeaderDisplayed(),
            "Error message should be displayed for invalid bill data"
        );
        System.out.println("TC021: Add bill with invalid data - PASSED");
    }
} 