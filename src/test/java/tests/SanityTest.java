package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SanityTest extends base.BaseTest {

    @Test(description = "TC025: Basic application sanity check")
    public void sanityCheck() {
        // Simple check to see if the application is accessible
        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.getTitle();
        
        System.out.println("Application URL: " + currentUrl);
        System.out.println("Page Title: " + pageTitle);
        
        // Basic assertion that we're on the right page
        Assert.assertTrue(
            currentUrl.contains("127.0.0.1") || 
            currentUrl.contains("localhost"),
            "Application should be accessible"
        );
        
        System.out.println("TC025: Basic application sanity check - PASSED");
    }
} 