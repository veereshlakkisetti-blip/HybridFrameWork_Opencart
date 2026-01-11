package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomeClass extends BasePage 
{
   
	public HomeClass(WebDriver driver)
	{
	 super(driver);
	}
    
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	WebElement InkMyAccount;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement InkRegister; // Changed to InkRegister to match method name
	@FindBy(xpath = "//a[normalize-space()='Login']")
	WebElement InkLogin;

	
	public void ClickRigister()
	{
		InkRegister.click();
	}
	
	public void ClickMyAccount()
	{
		InkMyAccount.click();
		
	}
	
	public void CLickLogin()
	{
		InkLogin.click();
	}
	
}
