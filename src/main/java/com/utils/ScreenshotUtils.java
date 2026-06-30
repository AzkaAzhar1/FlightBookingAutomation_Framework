package com.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
class ScreenshotUtils {
	
private static final Logger logger = LogManager.getLogger(WaitUtils.class);

private WebDriver driver;
    
public ScreenshotUtils(WebDriver driver) {
    this.driver = driver;
}

/**
 * Capture screenshot and save it in the screenshots folder.
 *
 * @param screenshotName Name of the screenshot
 * @return Absolute path of the saved screenshot
 */
	
public String CaptureScreenshot(String screenshotname) {
	String timeStamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    String filePath = "test-output/screenshots/" + screenshotname + "_" + timeStamp + ".png";

    try {

        File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File destinationFile = new File(filePath);

        destinationFile.getParentFile().mkdirs();

        Files.copy(sourceFile.toPath(),
                destinationFile.toPath(),
                StandardCopyOption.REPLACE_EXISTING);

        logger.info("Screenshot saved successfully: {}", filePath);

        return destinationFile.getAbsolutePath();

    } catch (IOException e) {

        logger.error("Failed to capture screenshot.", e);

        return null;
    }
}
}
