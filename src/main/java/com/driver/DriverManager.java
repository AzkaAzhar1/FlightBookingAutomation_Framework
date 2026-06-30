package com.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {
	
	private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
 
    /**
     * Initialize WebDriver based on specified browser type
     */
    public static WebDriver initializeDriver(String browserName) {
        logger.info("Initializing WebDriver for browser: " + browserName);
        
        WebDriver webDriver = null;
        
        switch (browserName.toLowerCase()) {
            case "chrome":
                webDriver = initializeChrome();
                break;
            case "firefox":
                webDriver = initializeFirefox();
                break;
            case "edge":
                webDriver = initializeEdge();
                break;
            default:
                logger.error("Browser type not supported: " + browserName);
                throw new IllegalArgumentException("Browser type not supported: " + browserName);
        }
        
        driver.set(webDriver);
        configureDriver(webDriver);
        logger.info("WebDriver initialized successfully");
        
        return webDriver;
    }
 
    /**
     * Initialize Chrome browser
     */
    private static WebDriver initializeChrome() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-blink-features=AutomationControlled");
        // Uncomment for headless mode
        // options.addArguments("--headless=new");
        return new ChromeDriver(options);
    }
 
    /**
     * Initialize Firefox browser
     */
    private static WebDriver initializeFirefox() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        // Uncomment for headless mode
        // options.addArguments("--headless");
        return new FirefoxDriver(options);
    }
 
    /**
     * Initialize Edge browser
     */
    private static WebDriver initializeEdge() {
        WebDriverManager.edgedriver().setup();
        return new EdgeDriver();
    }
 
    /**
     * Configure WebDriver settings
     */
    private static void configureDriver(WebDriver webDriver) {
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(
            java.time.Duration.ofSeconds(10)
        );
    }
 
    /**
     * Get WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            logger.warn("WebDriver is null. Please initialize the driver first.");
        }
        return driver.get();
    }
 
    /**
     * Quit WebDriver
     */
    public static void quitDriver() {
        WebDriver webDriver = driver.get();
        if (webDriver != null) {
            logger.info("Closing WebDriver");
            webDriver.quit();
            driver.remove();
        }
    }

}
