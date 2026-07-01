package com.tests;

import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.Signup;
import com.utils.ConfigReader;

public class SignupTest extends BaseTest{
		
	@Test
	public void SignUp() {
		
        logger.info("===== Valid Login Test Started =====");
        Signup signupPage = new Signup(driver);

        signupPage.signupWithValidDetails(

                ConfigReader.getProperty("test.firstname"),
                ConfigReader.getProperty("test.lastname"),
                ConfigReader.getProperty("test.email"),
                ConfigReader.getProperty("test.signup.password"),
                ConfigReader.getProperty("test.confirm.password"),
                ConfigReader.getProperty("test.security.answer")

        );

        logger.info("========== Signup Test Completed ==========");
    }
}

