package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.base.BasePage;

public class Loginpage extends BasePage{
	
	 private static final By EMAIL_FIELD = By.id("email");
	 private static final By PASSWORD_FIELD = By.id("password");
	  private static final By LOGIN_BUTTON = By.xpath("//button[normalize-space()='Login']");

	public Loginpage(WebDriver driver) {
		super(driver);
	}
	
	public void LoginWithValidCredentials(String email, String password) {
        logger.info("Entering email: " + email);
        sendKeys(EMAIL_FIELD, email);
        logger.info("entering password");
        sendKeys(PASSWORD_FIELD, password);
        click(LOGIN_BUTTON);
        
        
	}
}
