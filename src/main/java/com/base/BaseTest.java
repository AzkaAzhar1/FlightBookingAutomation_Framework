package com.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.driver.DriverManager;
import com.utils.ConfigReader;


public class BaseTest {

	
	protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    
    protected static final String BASE_URL = ConfigReader.getProperty("base.url");
    protected static final String BROWSER = ConfigReader.getProperty("browser");
    protected static final String Signup_URL = ConfigReader.getProperty("signup.url");
    protected static final int EXPLICIT_WAIT = Integer.parseInt(
        ConfigReader.getProperty("explicit.wait.timeout")
    );
    protected static final int IMPLICIT_WAIT = Integer.parseInt(
        ConfigReader.getProperty("implicit.wait.timeout")
    );
 
    /**
     * Suite level setup - runs once before all tests
     */
    @BeforeSuite(alwaysRun = true)
    public void suiteSetUp() {
        logger.info("========== Test Suite Started ==========");
    }
 
    /**
     * Method level setup - runs before each test
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        logger.info("========== Test Method Started ==========");
        driver = DriverManager.initializeDriver(BROWSER);
        driver.get(Signup_URL);
        logger.info("Navigated to: " + BASE_URL);
    }
 
    /**
     * Method level teardown - runs after each test
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("========== Test Method Ended ==========");
        DriverManager.quitDriver();
    }
 
    /**
     * Suite level teardown - runs once after all tests
     */
    @AfterSuite(alwaysRun = true)
    public void suiteTearDown() {
        logger.info("========== Test Suite Ended ==========");
    }
}
