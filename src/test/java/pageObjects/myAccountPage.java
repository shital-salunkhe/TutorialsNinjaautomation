package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class myAccountPage  extends BasePage{
	
	public myAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement msgHeading;

	@FindBy(xpath="//a[text()='Logout']") ///added in step 6
	WebElement lnkLogout; 
	
	public boolean isMyAccountPageExist()
	{
		try {
			
		return (msgHeading.isDisplayed());
		
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void clickLogout()
	{
		lnkLogout.click();
	}
}
