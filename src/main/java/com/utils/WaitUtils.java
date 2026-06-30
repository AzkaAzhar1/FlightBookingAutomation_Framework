package com.utils;

import java.time.Duration;
import org.openqa.selenium.TimeoutException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    
	private WebDriver driver;
	private WebDriverWait wait;
	
	public WaitUtils(WebDriver driver, int timeout) {
		this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));		}
	
	
	/**
     * Wait until element is visible
     */
    public WebElement waitForElementVisible(By locator) {

        logger.info("Waiting for element to become visible: {}", locator);

        try {

            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        } catch (TimeoutException e) {

            logger.error("Element was not visible within timeout: {}", locator);

            throw e;
        }
    }

    /**
     * Wait until element is clickable
     */
    public WebElement waitForElementClickable(By locator) {

        logger.info("Waiting for element to become clickable: {}", locator);

        try {

            return wait.until(ExpectedConditions.elementToBeClickable(locator));

        } catch (TimeoutException e) {

            logger.error("Element was not clickable within timeout: {}", locator);

            throw e;
        }
    }

    /**
     * Wait until element is present in DOM
     */
    public WebElement waitForElementPresent(By locator) {

        logger.info("Waiting for element presence: {}", locator);

        try {

            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

        } catch (TimeoutException e) {

            logger.error("Element not found within timeout: {}", locator);

            throw e;
        }
    }
    
    public WebElement waitForElementVisible(WebElement element) {

        logger.info("Waiting for WebElement to become visible.");

        try {

            return wait.until(ExpectedConditions.visibilityOf(element));

        } catch (TimeoutException e) {

            logger.error("WebElement was not visible within timeout.");

            throw e;
        }
    }

}


