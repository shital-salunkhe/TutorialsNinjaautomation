package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.myAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test
	public void verify_Login()
	{
		logger.info("****Starting TC002_LoginTest**** ");
		try {
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		//MyAccount
		
		myAccountPage mp=new myAccountPage(driver);
		 boolean targetpage=mp.isMyAccountPageExist();
		
//		Assert.assertEquals(targetpage, true,"Login Failed");
		 
		 Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		 logger.info("*****Finished TC002_LoginTest*****");
	}
}
