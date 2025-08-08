package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    public static void setupDriver(String browser) {
        WebDriver webDriver;
        try {
            switch (browser.toLowerCase()) {
                case "chrome":
                    System.out.println("Setting up ChromeDriver...");
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--headless=new");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    webDriver = new ChromeDriver(options);
                    break;
                case "firefox":
                    System.out.println("Setting up FirefoxDriver...");
                    WebDriverManager.firefoxdriver().setup();
                    webDriver = new FirefoxDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Browser " + browser + " is not supported.");
            }
            webDriver.manage().window().maximize();
            setDriver(webDriver);
            System.out.println("WebDriver setup complete.");
        } catch (Exception e) {
            System.out.println("WebDriver setup failed: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}


