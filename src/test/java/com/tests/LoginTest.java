package com.tests;

import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.Loginpage;
import com.utils.ConfigReader;

public class LoginTest extends BaseTest{
	
	@Test
	public void verifyvalidlogin() {
        logger.info("===== Valid Login Test Started =====");
		Loginpage Lp = new Loginpage(driver);
		Lp.LoginWithValidCredentials(
				ConfigReader.getProperty("test.username"),
				ConfigReader.getProperty("test.password"));

        logger.info("===== Valid Login Test Completed =====");
				
		
	}
	

}
