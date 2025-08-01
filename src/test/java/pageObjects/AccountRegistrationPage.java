package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	//constructor
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locator
	

@FindBy(xpath="//input[@id='input-firstname']")
WebElement txtFirstName;
@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtLastName;
@FindBy(xpath="//input[@id='input-email']")
WebElement txtEmail;
@FindBy(xpath="//input[@id='input-telephone']")
WebElement txtPhoneNo;
@FindBy(xpath="//input[@id='input-password']")
WebElement txtpassword;
@FindBy(xpath="//input[@id='input-confirm']")
WebElement  txtconfPassword ;

//@FindBy(xpath="//div[@class='form-group']")
//WebElement radioSubscribe;

@FindBy(xpath="//input[@name='agree']")
WebElement chkBoxAgree;
@FindBy(xpath="//input[@value='Continue']")
WebElement btncontinue;

@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
WebElement msgConfirmation;

public void setFirstName(String fName)
{
	txtFirstName.sendKeys(fName);
}

public void setLastName(String lName)
{
	txtLastName.sendKeys(lName);
}
public void setEmail(String email)
{
	txtEmail.sendKeys(email);
}
public void setPhNumber(String phoneno)
{
	txtPhoneNo.sendKeys(phoneno);
}

public void setPassword(String password)
{
	txtpassword.sendKeys(password);
}

public void setConfPassword( String confPassword)
{
	txtconfPassword.sendKeys(confPassword);
}

public void selectCheckBox()
{
	chkBoxAgree.click();
}

public void btnSubmit() {
	btncontinue.click();
}

public String getConfiramtionMsg()
{
	try {
		return (msgConfirmation.getText());
	}
	catch(Exception e)
	{
		return (e.getMessage());
	}
}

}
