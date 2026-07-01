package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.base.BasePage;

public class Signup extends BasePage{
	
	private static final By Firstname_FIELD = By.id("first_name");
	private static final By Lastname_FIELD = By.id("last_name");
	private static final By Email_FIELD = By.id("email");
	private static final By Password_FIELD = By.id("password");
	private static final By ConfirmedPassword_FIELD = By.id("confirm_password");
	private static final By SecurityCheck_FIELD = By.id("captcha_answer");
	private static final By Check_box = By.xpath("//span[contains(@class,'checkbox-icon')]");
	private static final By CreateAccount_Button = By.xpath("//span[normalize-space()='Create Account']");
	
	
	
	public Signup(WebDriver driver) {
		super(driver);
	}
	
	public void signupWithValidDetails(String firstName,
            String lastName,
            String email,
            String password,
            String confirmPassword,
            String securityAnswer) {
		
		logger.info("Entering firstname:" + firstName);
       sendKeys(Firstname_FIELD, firstName);
       
       logger.info("Entering lastname:" + lastName);
       sendKeys(Lastname_FIELD, lastName);
       
       logger.info("Entering email:"+ email);
       sendKeys(Email_FIELD, email);
       
      logger.info("Entering password");
    sendKeys(Password_FIELD, password);
    
    logger.info("Entering confirmed password");
    sendKeys(ConfirmedPassword_FIELD, confirmPassword);
    
    logger.info("checking the capta box");
    click(Check_box);
    
    logger.info("Entering security check answer");
    sendKeys(SecurityCheck_FIELD, securityAnswer);
    
    logger.info("clicking the create account button");
    click(CreateAccount_Button);
    
	}
	

}
