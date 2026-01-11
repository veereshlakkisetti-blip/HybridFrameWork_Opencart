package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomeClass;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;

public class LoginTest extends BaseClass
{
         @Test(groups={"Sanity","Master"})
         public void verify_login()
         {
	      logger.info("******Starting LoginTest*******");
	      
	      
	      
	      try 
	      {
	    	 
	      // Home page
	      HomeClass hs = new HomeClass(driver);
	      hs.ClickMyAccount();
	      hs.CLickLogin();
	      
	      // Login Page
	      LoginPage lp = new LoginPage(driver);
	      lp.setEmail(p.getProperty("email"));
	      
	      lp.setPassword(p.getProperty("password"));
	      
	      lp.clickLogin();
	      
	      
	      // My Account Page
	      
	      MyAccount macc=new MyAccount(driver);
	      boolean targerpage=macc.isAccountPageExist();
	      Assert.assertTrue(targerpage);
	      
          }
	      catch(Exception e)
	      {
	    	  Assert.fail();
	      }
	      
	      logger.info("*********Login Test Finished*********");
	    	  
	      }

}
