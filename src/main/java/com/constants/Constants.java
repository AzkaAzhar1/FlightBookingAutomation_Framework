package com.constants;

public class Constants {

    private Constants() {
        // Prevent instantiation
    }

    // Project Path
    public static final String PROJECT_PATH = System.getProperty("user.dir");

    // Configuration
    public static final int DEFAULT_WAIT = 10;

    // Output Paths
    public static final String SCREENSHOT_PATH = PROJECT_PATH + "/test-output/screenshots/";

    public static final String REPORT_PATH = PROJECT_PATH + "/test-output/reports/";

    public static final String LOG_PATH = PROJECT_PATH + "/test-output/logs/";

    // Browsers
    public static final String CHROME = "chrome";
    public static final String FIREFOX = "firefox";
    public static final String EDGE = "edge";
}

