package com.utils;


import java.util.ArrayList;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;

	public class WindowUtils {

	    private static final Logger logger = LogManager.getLogger(WindowUtils.class);

	    private WebDriver driver;

	    public WindowUtils(WebDriver driver) {
	        this.driver = driver;
	    }

	    /**
	     * Switch to window using title.
	     *
	     * @param windowTitle Title of the window
	     */
	    public void switchToWindow(String windowTitle) {

	        try {

	            logger.info("Switching to window with title: {}", windowTitle);

	            Set<String> windows = driver.getWindowHandles();

	            for (String window : windows) {

	                driver.switchTo().window(window);

	                if (driver.getTitle().equals(windowTitle)) {

	                    logger.info("Successfully switched to window: {}", windowTitle);

	                    return;
	                }
	            }

	            throw new NoSuchWindowException("Window not found: " + windowTitle);

	        } catch (NoSuchWindowException e) {

	            logger.error("Window not found: {}", windowTitle, e);

	            throw e;
	        }
	    }

	    /**
	     * Switch to window using index.
	     *
	     * @param index Window index
	     */
	    public void switchToWindow(int index) {

	        try {

	            ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());

	            driver.switchTo().window(windows.get(index));

	            logger.info("Switched to window index: {}", index);

	        } catch (Exception e) {

	            logger.error("Unable to switch to window index: {}", index, e);

	            throw e;
	        }
	    }

	    /**
	     * Close current window.
	     */
	    public void closeCurrentWindow() {

	        logger.info("Closing current window.");

	        driver.close();
	    }

	    /**
	     * Switch back to parent window.
	     *
	     * @param parentWindow Parent window handle
	     */
	    public void switchToParentWindow(String parentWindow) {

	        logger.info("Switching back to parent window.");

	        driver.switchTo().window(parentWindow);
	    }

	    /**
	     * Get current window handle.
	     *
	     * @return Current window handle
	     */
	    public String getCurrentWindowHandle() {

	        return driver.getWindowHandle();
	    }

	    /**
	     * Get all window handles.
	     *
	     * @return Set of window handles
	     */
	    public Set<String> getAllWindowHandles() {

	        return driver.getWindowHandles();
	    }
}
