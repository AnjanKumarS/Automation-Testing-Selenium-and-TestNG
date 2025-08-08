package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class InvestmentsPage {

    private WebDriver driver;
    private CommonMethods cm;

    @FindBy(xpath = "//h1[contains(text(),'Investments')]")
    private WebElement investmentsHeader;

    @FindBy(css = "button[data-bs-target='#addInvestmentModal']")
    private WebElement addInvestmentButton;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "type")
    private WebElement typeSelect;

    @FindBy(id = "purchase_date")
    private WebElement purchaseDateInput;

    @FindBy(id = "purchase_price")
    private WebElement purchasePriceInput;

    @FindBy(id = "quantity")
    private WebElement quantityInput;

    @FindBy(id = "current_value")
    private WebElement currentValueInput;

    @FindBy(css = "#addInvestmentModal button[type='submit'].btn-primary")
    private WebElement saveInvestmentButton;

    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    private WebElement successMessage;

    @FindBy(xpath = "//div[contains(@class,'alert-danger')]")
    private WebElement errorMessage;

    public InvestmentsPage(WebDriver driver) {
        this.driver = driver;
        this.cm = new CommonMethods(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isInvestmentsHeaderDisplayed() {
        try {
            return cm.waitForElementVisibility(investmentsHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAddInvestmentButton() {
        cm.clickElement(addInvestmentButton);
    }

    public void enterInvestmentDetails(String name, String type, String purchaseDate, String purchasePrice, String quantity, String currentValue) {
        cm.enterText(nameInput, name);

        cm.waitForElementVisibility(typeSelect);
        new Select(typeSelect).selectByVisibleText(type);

        cm.enterText(purchaseDateInput, purchaseDate);
        cm.enterText(purchasePriceInput, purchasePrice);
        cm.enterText(quantityInput, quantity);
        cm.enterText(currentValueInput, currentValue);
    }

    public void clickSaveInvestmentButton() {
        cm.clickElement(saveInvestmentButton);
    }

    public String getSuccessMessage() {
        try {
            return cm.waitForElementVisibility(successMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getErrorMessage() {
        try {
            return cm.waitForElementVisibility(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getPageTitle() {
        return cm.getPageTitle();
    }

    public String getLastInvestmentName() {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            if (rows.isEmpty()) return "";
            List<WebElement> cells = rows.get(rows.size() - 1).findElements(By.tagName("td"));
            return cells.get(0).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isInvestmentInTable(String investmentName) {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                if (!cells.isEmpty() && cells.get(0).getText().trim().equalsIgnoreCase(investmentName.trim())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLastInvestmentDeleteButton() {
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector("table.table tbody tr"));
            if (rows.isEmpty()) return;

            WebElement lastRow = rows.get(rows.size() - 1);
            List<WebElement> cells = lastRow.findElements(By.tagName("td"));
            if (cells.size() < 7) return;

            WebElement deleteBtn = cells.get(6).findElement(By.cssSelector(".btn-outline-danger"));

            // Scroll and click
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteBtn);
            cm.clickElement(deleteBtn);

            // Confirm delete
            WebElement confirmDeleteBtn = driver.findElement(By.cssSelector(".modal.show .btn-danger"));
            cm.clickElement(confirmDeleteBtn);
        } catch (Exception e) {
            System.out.println("Error during delete: " + e.getMessage());
        }
    }
}
