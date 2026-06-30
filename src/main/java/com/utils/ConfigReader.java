package com.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
public class ConfigReader {
	
	private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";
 
    static {
        try {
            properties = new Properties();
            FileInputStream file = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(file);
            file.close();
            logger.info("Configuration properties loaded successfully from: " + CONFIG_FILE_PATH);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: " + CONFIG_FILE_PATH, e);
            throw new RuntimeException("Configuration file not found or cannot be read: " + CONFIG_FILE_PATH);
        }
    }
 
    /**
     * Get property value
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found: " + key);
            return "";
        }
        return value.trim();
    }
 
    /**
     * Get property value with default value if not found
     */
    public static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key, defaultValue);
        return value.trim();
    }

}
