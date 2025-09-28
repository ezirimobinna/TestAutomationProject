package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is valid  - login success - test pass  - logout
Data is valid -- login failed - test fail

Data is invalid - login success - test fail  - logout
Data is invalid -- login failed - test pass
*/

public class TC003_LoginDDT extends BaseClass
{
	 
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups = "Datadriven")   // getting data provider from different class //Setup data provider in this class
	public void verify_loginDDT (String email, String pwd, String exp)
	{
		
		logger.info("******** starting TC_003_LoginDDT *********");
		
		try {
		
		// Home page
		HomePage hp=new HomePage(driver);
		
		
		logger.info("Click on login");
		hp.clickMylogin();
		
		//Create a method for LoginPage
		
		LoginPage lp=new LoginPage(driver);
		lp.setUsername(exp);
		lp.setPassword(pwd);
		lp.clicklogin();
		
		//My Account Page
		
		MyAccountPage mop=new MyAccountPage(driver);
		boolean targetPage=mop.isMyAccountPageExists();
		
		
		//Valid Data conditions
		if(exp.equalsIgnoreCase("Valid"))
		{
			if (targetPage==true)
			{
				mop.clickLogout();          //Login is successful here
				Assert.assertTrue(true);   //Assertion is alwals after the actions.
				
			}
			else 
			{
				Assert.assertTrue(false);   //Login is not successful here
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
			mop.clickLogout();
			Assert.assertTrue(false);  //Remember login is successful here
			}
		else
		{
			Assert.assertTrue(true);  //Login failed here	
		}
	}
}
		catch(Exception e)
		{
			Assert.fail("An exception occurred: " + e.getMessage());
		}
		logger.info("******** Finished TC_003_LoginDDT *********");
  }
}
