package com.itlearn.utilities;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BrowserFactory {
    public static WebDriver startApplication(WebDriver driver, String browserName, String appUrl) {
        
        if (browserName.equals("Chrome")) {
            // FIX: Comment out this line so Selenium Manager handles the version automatically
            // System.setProperty("webdriver.chrome.driver", "./Drivers/chromedriver.exe");
            
            ChromeOptions op = new ChromeOptions();
            op.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(op);
        } 
        else if (browserName.equals("Firefox")) {
            // You can comment this out too if you have geckodriver issues later
            // System.setProperty("webdriver.gecko.driver", "./Drivers/geckodriver.exe");
            driver = new FirefoxDriver();
        } 
        else if (browserName.equals("IE")) {
            // System.setProperty("webdriver.ie.driver", "./Drivers/IEDriverServer.exe");
            driver = new InternetExplorerDriver();
        } 
        else {
            System.out.println("We do not support this browser ");
        }

        if (driver != null) {
            driver.manage().window().maximize();
            
            // Timeout settings (Correctly placed before driver.get)
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            
            driver.get(appUrl);
        }

        return driver;
    }

    public static void quitBrowser(WebDriver driver) {
        if (driver != null) {
            driver.quit();
        }
    }
}