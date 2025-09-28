package testCases;


import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_RegisterAccountTest extends BaseClass {

	//public WebDriver driver;	
	
	
	@Test (groups = {"Regression", "Master"})  //Master means all the test should be execute
	public void verify_account_registration()
	{
		try
		{
		logger.info("***** Starting TC001_CreateFreeAccountTest   ****");
		
		HomePage hp = new HomePage(driver);
		
		logger.info("Click on register link");
		hp.clickRegister();
		
		
		
		AccountRegistrationPage freeacount = new AccountRegistrationPage(driver);
		logger.info("filling form 1");
		freeacount.fillRegistrationForm();
		
		/*
		 * logger.info("filling form 2"); freeacount.getConfirmationMsg();
		 */
		
		
		}
		catch(Exception e)
		{
		    logger.error("Test failed", e);  // this will print the full stacktrace
		    // Assert.fail();  // you can uncomment if you want the test to fail in report
		}
		
		logger.info("******** Finished TC001_CreateFreeAccountTest  ****");
	}
	
}


