package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class ExpensePage {

    private WebDriver driver;
    private CommonMethods cm;

    @FindBy(xpath = "//h1[contains(text(),\"Expenses\")]")
    private WebElement expensesHeader;

    @FindBy(css = "button[data-bs-target='#addExpenseModal']")
    private WebElement addExpenseButton;

    @FindBy(id = "addExpenseModal")
    private WebElement addExpenseModal;

    @FindBy(id = "date")
    private WebElement expenseDateInput;

    @FindBy(id = "category")
    private WebElement expenseCategorySelect;

    @FindBy(id = "description")
    private WebElement expenseDescriptionInput;

    @FindBy(id = "amount")
    private WebElement expenseAmountInput;

    @FindBy(xpath = "//button[@type='submit' and contains(text(), 'Save Expense')]")
    private WebElement saveExpenseButton;

    @FindBy(xpath = "//table[@id='expensesTable']/tbody/tr[1]/td[3]")
    private WebElement lastExpenseDescription;

    @FindBy(xpath = "//table[@id='expensesTable']/tbody/tr[1]/td[4]")
    private WebElement lastExpenseAmount;

    @FindBy(xpath = "//table[@id='expensesTable']/tbody/tr[1]/td[5]/button[contains(@class,'btn-outline-danger')]")
    private WebElement lastExpenseDeleteButton;

    @FindBy(css = "#addExpenseModal .btn-close")
    private WebElement addExpenseModalCloseButton;

    @FindBy(xpath = "//div[contains(@class,'modal') and contains(@id,'deleteExpenseModal') and contains(@class,'show')]//button[contains(text(),'Delete')]")
    private WebElement confirmDeleteButton;

    public ExpensePage(WebDriver driver) {
        this.driver = driver;
        this.cm = new CommonMethods(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isExpensesHeaderDisplayed() {
        try {
            return cm.waitForElementVisibility(expensesHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAddExpenseButton() {
        closeAddExpenseModalIfOpen();
        cm.clickElement(addExpenseButton);
    }

    public void waitForAddExpenseModal() {
        cm.waitForElementVisibility(addExpenseModal);
    }

    public void enterExpenseDate(String date) {
        cm.waitForElementVisibility(expenseDateInput).click();
        expenseDateInput.clear();
        expenseDateInput.sendKeys(Keys.CONTROL + "a");
        expenseDateInput.sendKeys(Keys.DELETE);
        expenseDateInput.sendKeys(date);
    }

    public void selectExpenseCategory(String category) {
        cm.waitForElementVisibility(expenseCategorySelect);
        new Select(expenseCategorySelect).selectByVisibleText(category);
    }

    public void enterExpenseDetails(String date, String category, String description, String amount) {
        enterExpenseDate(date);
        selectExpenseCategory(category);
        cm.enterText(expenseDescriptionInput, description);
        cm.enterText(expenseAmountInput, amount);
    }

    public void clickSaveExpenseButton() {
        cm.clickElement(saveExpenseButton);
    }

    public String getLastExpenseDescription() {
        try {
            return cm.waitForElementVisibility(lastExpenseDescription).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getLastExpenseAmount() {
        try {
            return cm.waitForElementVisibility(lastExpenseAmount).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void clickLastExpenseDeleteButton() {
        cm.clickElement(lastExpenseDeleteButton);
    }

    public void confirmDeleteExpense() {
        cm.clickElement(confirmDeleteButton);
    }

    public String getPageTitle() {
        return cm.getPageTitle();
    }

    public void closeAddExpenseModalIfOpen() {
        try {
            if (addExpenseModal.isDisplayed()) {
                cm.clickElement(addExpenseModalCloseButton);
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.invisibilityOf(addExpenseModal));
            }
        } catch (Exception ignored) {
        }
    }
}
