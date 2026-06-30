package com.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

	public class AlertUtils {

	    private static final Logger logger = LogManager.getLogger(AlertUtils.class);

	    private WebDriver driver;

	    public AlertUtils(WebDriver driver) {
	        this.driver = driver;
	    }

	    /**
	     * Accept the alert.
	     */
	    public void acceptAlert() {

	        try {

	            logger.info("Accepting alert.");

	            driver.switchTo().alert().accept();

	        } catch (NoAlertPresentException e) {

	            logger.error("No alert present.", e);

	            throw e;
	        }
	    }

	    /**
	     * Dismiss the alert.
	     */
	    public void dismissAlert() {

	        try {

	            logger.info("Dismissing alert.");

	            driver.switchTo().alert().dismiss();

	        } catch (NoAlertPresentException e) {

	            logger.error("No alert present.", e);

	            throw e;
	        }
	    }

	    /**
	     * Get alert text.
	     *
	     * @return Alert message
	     */
	    public String getAlertText() {

	        try {

	            logger.info("Getting alert text.");

	            Alert alert = driver.switchTo().alert();

	            return alert.getText();

	        } catch (NoAlertPresentException e) {

	            logger.error("No alert present.", e);

	            throw e;
	        }
	    }

	    /**
	     * Enter text into a prompt alert.
	     *
	     * @param text Text to enter
	     */
	    public void sendKeysToAlert(String text) {

	        try {

	            logger.info("Sending text to alert.");

	            Alert alert = driver.switchTo().alert();

	            alert.sendKeys(text);

	        } catch (NoAlertPresentException e) {

	            logger.error("No alert present.", e);

	            throw e;
	        }
	    }

	    /**
	     * Check whether an alert is present.
	     *
	     * @return true if alert exists, otherwise false
	     */
	    public boolean isAlertPresent() {

	        try {

	            driver.switchTo().alert();

	            logger.info("Alert is present.");

	            return true;

	        } catch (NoAlertPresentException e) {

	            logger.info("Alert is not present.");

	            return false;
	        }
	    
	    }
	}
	
