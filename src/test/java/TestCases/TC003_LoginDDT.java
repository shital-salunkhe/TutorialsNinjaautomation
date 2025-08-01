package TestCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.myAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	
	
	@Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class)
	public void verify_loginDDT(String email,String pwd,String expresult)
	{
		
		logger.info("****Starting TC002_LoginTest**** ");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
		//MyAccount
		
		
		myAccountPage mp=new myAccountPage(driver);
		 boolean targetpage=mp.isMyAccountPageExist();
		 
		 
		 /*Data is valid  - login success - test pass  - logout
			Data is valid -- login failed - test fail

			Data is invalid - login success - test fail  - logout
			Data is invalid -- login failed - test pass
			*/
		 
		 if(expresult.equalsIgnoreCase("valid"))
		 {
			 if(targetpage==true)
			 {
				 Assert.assertTrue(true);
				 mp.clickLogout();
			 }
			 else
			 {
				 Assert.assertTrue(false);
				 
			 }
			 
		 }
		 
		 if(expresult.equalsIgnoreCase("invalid"))
		 {
			 if(targetpage==true)
			 {
				 mp.clickLogout();
				 Assert.assertTrue(false);
			 }
			 else
			 {
				 Assert.assertTrue(true);
			 }
		 }
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		 
		 logger.info("****finish TC002_LoginTest**** ");
	}
}
