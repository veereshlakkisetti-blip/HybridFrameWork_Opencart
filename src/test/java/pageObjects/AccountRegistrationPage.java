package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage


{

	public AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
		
	}

	

	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstName;
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastName;
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtEmail;
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txtNumber;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtPassword;
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtcnfPasswrord;
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdPolicy;
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	public void setFirstName (String fname)
	{
		txtFirstName.sendKeys(fname);
	}
	
	public void SetLastName (String lname)
	{
		txtLastName.sendKeys(lname);
	}
	
	public void setEmail (String email)
	{
		txtEmail.sendKeys(email);
	}
	
	public void SetTelephoneNumber(String Tel)
	{
		txtNumber.sendKeys(Tel);	
		
	}
	public void setPassword (String password)
	{
		txtPassword.sendKeys(password);
	}
	public void setcnfPassword (String password)
	{
		txtcnfPasswrord.sendKeys(password);
	}
	
	public void setPrivicyPolicy ()
	{
		chkdPolicy.click();
	}
	public void clickContinue ()
	{
		btnContinue.click();
	}

	
	public String getConfirmationMsg()
	{
	try
	{
		return (msgConfirmation.getText());
		
	}
	catch(Exception e)
	{
		return "";
		
	}
}


}
	

	


