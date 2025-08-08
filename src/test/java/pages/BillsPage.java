package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class BillsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public BillsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(),'Bills')]")
    private WebElement billsHeader;

    @FindBy(css = "button[data-bs-target='#addBillModal']")
    private WebElement addBillButton;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "category")
    private WebElement categorySelect;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "due_date")
    private WebElement dueDateInput;

    @FindBy(id = "is_recurring")
    private WebElement isRecurringCheckbox;

    @FindBy(id = "recurrence_frequency")
    private WebElement recurrenceFrequencySelect;

    @FindBy(css = "#addBillModal button[type='submit'].btn-primary")
    private WebElement saveBillButton;

    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    private WebElement successMessage;

    @FindBy(xpath = "//div[contains(@class,'alert-danger')]")
    private WebElement errorMessage;

    public boolean isBillsHeaderDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(billsHeader)).isDisplayed();
        } catch (TimeoutException e) {
            System.out.println("[ERROR] Bills header not visible: " + e.getMessage());
            return false;
        }
    }

    public void clickAddBillButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addBillButton)).click();
    }

    public void enterBillDetails(String name, String amount, String dueDate) {
        wait.until(ExpectedConditions.visibilityOf(nameInput)).clear();
        nameInput.sendKeys(name);

        // Select category (1st index as default)
        new Select(categorySelect).selectByIndex(1);

        wait.until(ExpectedConditions.visibilityOf(amountInput)).clear();
        amountInput.sendKeys(amount);

        wait.until(ExpectedConditions.visibilityOf(dueDateInput)).clear();
        dueDateInput.sendKeys(dueDate);
    }

    public void clickSaveBillButton() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBillButton)).click();
    }

    public String getSuccessMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    public String getLastBillName() {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            if (rows.isEmpty()) return "";
            List<WebElement> cells = rows.get(rows.size() - 1).findElements(By.tagName("td"));
            return cells.get(0).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getLastBillStatus() {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            if (rows.isEmpty()) return "";
            List<WebElement> cells = rows.get(rows.size() - 1).findElements(By.tagName("td"));
            return cells.get(4).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public void clickLastBillMarkPaidButton() {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            if (rows.isEmpty()) return;

            WebElement markPaidBtn = rows.get(rows.size() - 1)
                    .findElements(By.tagName("td")).get(6)
                    .findElement(By.cssSelector(".btn-outline-success"));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", markPaidBtn);
            wait.until(ExpectedConditions.elementToBeClickable(markPaidBtn)).click();

            // Wait for confirmation modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal.show")));
            Thread.sleep(300);

            WebElement confirmPaidBtn = driver.findElement(By.cssSelector(".modal.show .btn-success"));
            wait.until(ExpectedConditions.elementToBeClickable(confirmPaidBtn)).click();
        } catch (Exception e) {
            System.out.println("[ERROR] Could not mark bill as paid: " + e.getMessage());
        }
    }

    public void clickLastBillDeleteButton() {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            if (rows.isEmpty()) return;

            WebElement deleteBtn = rows.get(rows.size() - 1)
                    .findElements(By.tagName("td")).get(6)
                    .findElement(By.cssSelector(".btn-outline-danger"));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteBtn);
            wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();

            // Wait for confirmation modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal.show")));
            Thread.sleep(300);

            WebElement confirmDeleteBtn = driver.findElement(By.cssSelector(".modal.show .btn-danger"));
            wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteBtn)).click();
        } catch (Exception e) {
            System.out.println("[ERROR] Could not delete bill: " + e.getMessage());
        }
    }

    public boolean isBillInTable(String billName) {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                if (!cells.isEmpty() && cells.get(0).getText().trim().equalsIgnoreCase(billName.trim())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
