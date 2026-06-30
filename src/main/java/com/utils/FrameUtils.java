package com.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FrameUtils {

	private static final Logger logger = LogManager.getLogger(FrameUtils.class);

    private WebDriver driver;

    public FrameUtils(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Switch to frame using WebElement.
     *
     * @param frameElement Frame WebElement
     */
    public void switchToFrame(WebElement frameElement) {

        try {

            logger.info("Switching to frame using WebElement.");

            driver.switchTo().frame(frameElement);

        } catch (NoSuchFrameException e) {

            logger.error("Frame not found.", e);

            throw e;
        }
    }

    /**
     * Switch to frame using locator.
     *
     * @param locator Frame locator
     */
    public void switchToFrame(By locator) {

        try {

            logger.info("Switching to frame using locator.");

            WebElement frame = driver.findElement(locator);

            driver.switchTo().frame(frame);

        } catch (NoSuchFrameException e) {

            logger.error("Frame not found.", e);

            throw e;
        }
    }

    /**
     * Switch to frame using index.
     *
     * @param index Frame index
     */
    public void switchToFrame(int index) {

        try {

            logger.info("Switching to frame using index: {}", index);

            driver.switchTo().frame(index);

        } catch (NoSuchFrameException e) {

            logger.error("Frame index not found.", e);

            throw e;
        }
    }

    /**
     * Switch to frame using name or id.
     *
     * @param nameOrId Frame name or id
     */
    public void switchToFrame(String nameOrId) {

        try {

            logger.info("Switching to frame: {}", nameOrId);

            driver.switchTo().frame(nameOrId);

        } catch (NoSuchFrameException e) {

            logger.error("Frame '{}' not found.", nameOrId, e);

            throw e;
        }
    }

    /**
     * Switch back to default content.
     */
    public void switchToDefaultContent() {

        logger.info("Switching back to default content.");

        driver.switchTo().defaultContent();
    }

    /**
     * Switch to parent frame.
     */
    public void switchToParentFrame() {

        logger.info("Switching to parent frame.");

        driver.switchTo().parentFrame();
    }
}
