package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    private WebDriver driver;
    private CommonMethods cm;

    @FindBy(xpath = "//h1[contains(text(),\"Dashboard\")]")
    private WebElement dashboardHeader;

    @FindBy(linkText = "Expenses")
    private WebElement expensesLink;

    @FindBy(linkText = "Budgets")
    private WebElement budgetsLink;

    @FindBy(linkText = "Bills")
    private WebElement billsLink;

    @FindBy(linkText = "Investments")
    private WebElement investmentsLink;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        cm = new CommonMethods(driver); // initialize helper
    }

    public boolean isDashboardHeaderDisplayed() {
        return cm.waitForElementVisibility(dashboardHeader).isDisplayed();
    }

    public void navigateToExpenses() {
        cm.clickElement(expensesLink);
    }

    public void navigateToBudgets() {
        cm.clickElement(budgetsLink);
    }

    public void navigateToBills() {
        cm.clickElement(billsLink);
    }

    public void navigateToInvestments() {
        cm.clickElement(investmentsLink);
    }

    public String getPageTitle() {
        return cm.getPageTitle();
    }
}
