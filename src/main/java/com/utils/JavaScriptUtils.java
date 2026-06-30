package com.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils {

    private static final Logger logger = LogManager.getLogger(JavaScriptUtils.class);
    
    private WebDriver driver;
    private JavascriptExecutor js;
    
    
    public JavaScriptUtils(WebDriver driver) {
    	this.driver = driver;
    	this.js = (JavascriptExecutor) driver;
    	
    }
    
    /**
     * Execute any JavaScript command.
     *
     * @param script JavaScript code
     * @param args Arguments for the script
     * @return Result returned by JavaScript
     */
    
    public Object executeScript(String script, Object... args) {

        logger.info("Executing JavaScript: {}", script);

        return js.executeScript(script, args);
    }
    /**
     * Scroll to a specific WebElement.
     *
     * @param element WebElement to scroll into view
     */
    public void scrollToElement(WebElement element) {

        logger.info("Scrolling to element.");

        js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
    }

    /**
     * Scroll to the top of the page.
     */
    public void scrollToTop() {

        logger.info("Scrolling to top of page.");

        js.executeScript("window.scrollTo(0,0);");
    }

    /**
     * Scroll to the bottom of the page.
     */
    public void scrollToBottom() {

        logger.info("Scrolling to bottom of page.");

        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
    }

    
}
