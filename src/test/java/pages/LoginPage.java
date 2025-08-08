package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class, 'alert-danger')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//div[contains(@class, 'alert')]")
    private List<WebElement> alertMessages;

    @FindBy(xpath = "//span[contains(@class, 'error') or contains(@class, 'invalid')]")
    private List<WebElement> errorSpans;

    @FindBy(xpath = "//div[contains(@class, 'text-danger')]")
    private List<WebElement> textDangerMessages;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        try {
            wait.until(ExpectedConditions.visibilityOf(emailInput));
            emailInput.clear();
            emailInput.sendKeys(email);
        } catch (TimeoutException e) {
            System.err.println("Email input not visible: " + e.getMessage());
        }
    }

    public void enterPassword(String password) {
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordInput));
            passwordInput.clear();
            passwordInput.sendKeys(password);
        } catch (TimeoutException e) {
            System.err.println("Password input not visible: " + e.getMessage());
        }
    }

    public void clickLoginButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        } catch (TimeoutException e) {
            System.err.println("Login button not clickable: " + e.getMessage());
        }
    }

    public String getErrorMessage() {
        try {
            // Use shorter timeout for error messages
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));

            if (isElementVisible(errorMessage)) {
                return errorMessage.getText().trim();
            }

            for (WebElement alert : alertMessages) {
                if (isElementVisible(alert)) {
                    return alert.getText().trim();
                }
            }

            for (WebElement span : errorSpans) {
                if (isElementVisible(span)) {
                    return span.getText().trim();
                }
            }

            for (WebElement danger : textDangerMessages) {
                if (isElementVisible(danger)) {
                    return danger.getText().trim();
                }
            }

            // Built-in browser validation (for required fields)
            String emailValidation = emailInput.getAttribute("validationMessage");
            if (emailValidation != null && !emailValidation.isEmpty()) {
                return emailValidation;
            }

            String passwordValidation = passwordInput.getAttribute("validationMessage");
            if (passwordValidation != null && !passwordValidation.isEmpty()) {
                return passwordValidation;
            }

        } catch (Exception e) {
            System.err.println("Error retrieving error message: " + e.getMessage());
        }
        return "";
    }

    private boolean isElementVisible(WebElement element) {
        try {
            return element != null && element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
