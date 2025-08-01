package TestCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import net.bytebuddy.utility.RandomString;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
 
   @Test
	public void verify_acoount_registration()
	{
	   //call homePage Method
	   logger.info("*******Starting TC001_AccountRegistrationTest******* ");
	   
	   
	   try {
	   HomePage hp=new HomePage(driver);
	   hp.clickMyAccount();
	   logger.info("Clicked on my account link");
	   hp.clickRegister();
	   logger.info("click on register link");
	   
	   //Call AccountPageMethod
	   AccountRegistrationPage repage=new AccountRegistrationPage(driver);
	   logger.info("providing customer details");
	   repage.setFirstName(randomString().toUpperCase());
	   repage.setLastName(randomString().toUpperCase());
	   repage.setEmail(randomString()+"@gmail.com");
	   repage.setPhNumber(randomNumber());
	   
	   //imp 
	   String password=randomAlphaNumeric();
	   repage.setPassword(password);
	   repage.setConfPassword(password);
	   
	   repage.selectCheckBox();
	   repage.btnSubmit();
	   
	   
	   logger.info("validating expected message..");
	  String confmsg= repage.getConfiramtionMsg();
	  if(confmsg.equals("Your Account Has Been Created!"))
	  {
	      Assert.assertTrue(true);
	  }
	  else
	  {
		  logger.error("Test Fail");
		   logger.debug("debug logs");
		   Assert.assertTrue(false);
	  }
	 
	   }
	   
	   catch(Exception e)
	   {
		   Assert.fail();
		   
	   }
	}
	
	
	
	
	
	
}
