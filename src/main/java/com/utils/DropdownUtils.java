package com.utils;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

	public class DropdownUtils {

	    private static final Logger logger = LogManager.getLogger(DropdownUtils.class);

	    /**
	     * Select dropdown option by visible text.
	     *
	     * @param element Dropdown WebElement
	     * @param visibleText Visible text to select
	     */
	    public void selectByVisibleText(WebElement element, String visibleText) {

	        logger.info("Selecting dropdown option by visible text: {}", visibleText);

	        Select select = new Select(element);

	        select.selectByVisibleText(visibleText);
	    }

	    /**
	     * Select dropdown option by value.
	     *
	     * @param element Dropdown WebElement
	     * @param value Value to select
	     */
	    public void selectByValue(WebElement element, String value) {

	        logger.info("Selecting dropdown option by value: {}", value);

	        Select select = new Select(element);

	        select.selectByValue(value);
	    }

	    /**
	     * Select dropdown option by index.
	     *
	     * @param element Dropdown WebElement
	     * @param index Index to select
	     */
	    public void selectByIndex(WebElement element, int index) {

	        logger.info("Selecting dropdown option by index: {}", index);

	        Select select = new Select(element);

	        select.selectByIndex(index);
	    }

	    /**
	     * Get the currently selected option.
	     *
	     * @param element Dropdown WebElement
	     * @return Selected option
	     */
	    public WebElement getFirstSelectedOption(WebElement element) {

	        logger.info("Getting selected dropdown option.");

	        Select select = new Select(element);

	        return select.getFirstSelectedOption();
	    }

	    /**
	     * Get all dropdown options.
	     *
	     * @param element Dropdown WebElement
	     * @return List of all options
	     */
	    public List<WebElement> getAllOptions(WebElement element) {

	        logger.info("Getting all dropdown options.");

	        Select select = new Select(element);

	        return select.getOptions();
	    }

	    /**
	     * Check whether dropdown supports multiple selection.
	     *
	     * @param element Dropdown WebElement
	     * @return true if multi-select
	     */
	    public boolean isMultiple(WebElement element) {

	        Select select = new Select(element);

	        return select.isMultiple();
	    }

	    /**
	     * Deselect all options (works only for multi-select dropdowns).
	     *
	     * @param element Dropdown WebElement
	     */
	    public void deselectAll(WebElement element) {

	        logger.info("Deselecting all options.");

	        Select select = new Select(element);

	        select.deselectAll();
	    }
}
