package com.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.utils.WaitUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BasePage {
	
	protected WebDriver driver;
    protected WaitUtils waitUtils;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    private static final int DEFAULT_WAIT = 10;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, DEFAULT_WAIT);
        PageFactory.initElements(driver, this);
    }

    /**
     * Returns the page title.
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Returns the current page URL.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Refreshes the current page.
     */
    public void refreshPage() {
        driver.navigate().refresh();
    }

    /**
     * Navigate back.
     */
    public void navigateBack() {
        driver.navigate().back();
    }

    /**
     * Navigate forward.
     */
    public void navigateForward() {
        driver.navigate().forward();
    }

    protected void sendKeys(By locator, String text) {
        logger.info("Typing text into element: " + locator);
        WebElement element = waitUtils.waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }
 
    /**
     * Type text into WebElement
     */
    protected void sendKeys(WebElement element, String text) {
        logger.info("Typing text into element");
      waitUtils.waitForElementVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    
    protected void click(By locator) { 
    	logger.info("Clicking on element: " + locator); 
    	WebElement element = waitUtils.waitForElementClickable(locator); 
    	element.click(); 
    	}
}
