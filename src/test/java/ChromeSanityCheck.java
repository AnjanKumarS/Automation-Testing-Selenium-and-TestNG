import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ChromeSanityCheck {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();  // Automatically sets up ChromeDriver
        WebDriver driver = new ChromeDriver();    // Launches Chrome
        driver.get("http://127.0.0.1:5002/auth/login");  // Loads your Flask app
        System.out.println("Title: " + driver.getTitle());  // Prints page title
        driver.quit();  // Closes the browser
    }
}
