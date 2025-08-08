package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class BudgetPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//h1[contains(text(),'Budgets')]")
    private WebElement budgetsHeader;

    @FindBy(css = "button[data-bs-target='#addBudgetModal']")
    private WebElement setBudgetButton;

    @FindBy(id = "amount")
    private WebElement budgetAmountInput;

    @FindBy(css = "#addBudgetModal button[type='submit'].btn-primary")
    private WebElement saveBudgetButton;

    @FindBy(id = "addBudgetModal")
    private WebElement addBudgetModal;

    @FindBy(id = "category")
    private WebElement categoryDropdown;

    @FindBy(id = "start_date")
    private WebElement startDateInput;

    @FindBy(id = "end_date")
    private WebElement endDateInput;

    @FindBy(css = ".modal.show .btn-danger")
    private WebElement confirmDeleteButton;

    public BudgetPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isBudgetsHeaderDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(budgetsHeader)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickSetBudgetButton() {
        wait.until(ExpectedConditions.elementToBeClickable(setBudgetButton)).click();
    }

    public void waitForBudgetModal() {
        wait.until(ExpectedConditions.visibilityOf(addBudgetModal));
    }

    public void waitForSaveBudgetButton() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBudgetButton));
    }

    public void enterBudgetAmount(String amount) {
        wait.until(ExpectedConditions.visibilityOf(budgetAmountInput)).clear();
        budgetAmountInput.sendKeys(amount);
    }

    public void selectCategory(String category) {
        wait.until(ExpectedConditions.visibilityOf(categoryDropdown));
        new Select(categoryDropdown).selectByVisibleText(category);
    }

    public void enterStartDate(String startDate) {
        wait.until(ExpectedConditions.visibilityOf(startDateInput)).clear();
        startDateInput.sendKeys(startDate);
    }

    public void enterEndDate(String endDate) {
        wait.until(ExpectedConditions.visibilityOf(endDateInput)).clear();
        endDateInput.sendKeys(endDate);
    }

    public void clickSaveBudgetButton() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBudgetButton)).click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class, 'alert-success')]"))).getText();
    }

    public String getWarningMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class, 'alert-warning')]"))).getText();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void confirmDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();
    }

    public void clickDeleteButtonForBudget(String category, String amount, String startDate, String endDate) {
        WebElement row = findRow(category, amount, startDate, endDate);
        if (row == null) {
            throw new NoSuchElementException("No matching budget row found for delete.");
        }
        WebElement deleteBtn = row.findElement(By.cssSelector(".btn-outline-danger"));
        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
    }

    public void clickEditButtonForBudget(String category, String amount, String startDate, String endDate) {
        WebElement row = findRow(category, amount, startDate, endDate);
        if (row == null) {
            throw new RuntimeException("Could not find row to edit.");
        }
        WebElement editBtn = row.findElement(By.cssSelector(".btn-outline-primary"));
        wait.until(ExpectedConditions.elementToBeClickable(editBtn)).click();
    }

    public boolean isBudgetPresentInTable(String category, String amount, String startDate, String endDate) {
        return findRow(category, amount, startDate, endDate) != null;
    }

    private WebElement findRow(String category, String amount, String startDate, String endDate) {
        List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 4) {
                String cat = cells.get(0).getText().trim();
                String amt = cells.get(1).getText().replaceAll("[^0-9.]", "").trim();
                String start = cells.get(2).getText().trim();
                String end = cells.get(3).getText().trim();
                if (cat.equalsIgnoreCase(category.trim()) &&
                    amt.equals(amount.trim()) &&
                    start.equals(startDate.trim()) &&
                    end.equals(endDate.trim())) {
                    return row;
                }
            }
        }
        return null;
    }
}
