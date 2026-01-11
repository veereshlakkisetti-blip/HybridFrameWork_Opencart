package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomeClass;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;
import utilities.DataProviders;

public class LoginDDT extends BaseClass {

	@Test(dataProvider ="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("***********Starting LoginTestDDT Test***************");
		
		 // Home page
	      
		try
	      {
		  HomeClass hs = new HomeClass(driver);
	      hs.ClickMyAccount();
	      hs.CLickLogin();
	      
	      // Login Page
	      
	      LoginPage lp = new LoginPage(driver);
	      lp.setEmail((email));
	      
	      lp.setPassword((pwd));
	      
	      lp.clickLogin();
	      
	      
	      // My Account Page
	      
	      MyAccount macc=new MyAccount(driver);
	      boolean targetpage=macc.isAccountPageExist();
	      if(exp.equalsIgnoreCase("Valid"))
	      {
	    	  if(targetpage==true)
	    	  {
	    		  macc.ClickLogout();
	    		  Assert.assertTrue(targetpage);
	    		  
	    	  }
	    	  else
	    	  {
	    		  Assert.assertTrue(false);
	    	  }
	      }
	       if(exp.equalsIgnoreCase("InValid"))
	      {
	    	  if(targetpage==true)
	    	  {
	    		  macc.ClickLogout();
	    		  Assert.assertFalse(false);
	    	  }
	    	  else
	    	  {
	    		  Assert.fail();
	    	  }
	      }
	       
	       }
	      catch(Exception e)
	      {
	    	  Assert.fail();
	      }
	{
	       logger.info("***********Finished LoginTestDDT Test***************");
	}
	

}
}
