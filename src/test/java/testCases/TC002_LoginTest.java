package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test (groups= {"Sanity","Master"})
	public void verify_login()
	{
		logger.info("******** Starting TC_002_LoginTest *******");
		
		try
		{
		//Home Page
		HomePage hp=new HomePage(driver);
		
				
		logger.info("Click on login");
		hp.clickMylogin();
		
		//Create a method for LoginPage
		
		LoginPage lp=new LoginPage(driver);
		lp.setUsername(p.getProperty("username"));
		lp.setPassword(p.getProperty("password"));
		lp.clicklogin();
		
		//My Account Page
		
		MyAccountPage mop=new MyAccountPage(driver);
		boolean targetPage=mop.isMyAccountPageExists();
		
		//Assert.assertEquals(targetPage, true, "Login failed"); OR
		
		Assert.assertTrue(targetPage);
		}
		catch (Exception e)
		{
			Assert.fail();
		}
		logger.info("******** Finished TC_002_LoginTest *******");
	}
}
