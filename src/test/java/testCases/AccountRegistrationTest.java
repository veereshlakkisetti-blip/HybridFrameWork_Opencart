package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.apache.commons.lang3.RandomStringUtils;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomeClass;
import testBase.BaseClass;


public class AccountRegistrationTest extends BaseClass 
{

	
	
	 @Test(groups={"Regression","Master"})
       public void verifyAccountRegistration()
       {
		 
		 // Loading config.property file
		 
		 
		  logger.info("*********Starting AccountRegistrationTest********");
		  
    	   try
    	   {           
    		
    	   HomeClass hs=new HomeClass(driver);
    	   hs.ClickMyAccount();
    	   logger.info("Clicked on MyAccount Link");
    	   
    	   hs.ClickRigister();
    	   
    	   logger.info("CLicked on Register Link");
    	   
    	   AccountRegistrationPage repage = new AccountRegistrationPage(driver);
    	   
    	   logger.info("Providing Customer details");
    	   repage.setFirstName(randomString().toUpperCase());
    	   repage.SetLastName(randomString().toUpperCase());
    	   repage.setEmail(randomString()+"@gmail.com");
    	   repage.SetTelephoneNumber(randomNumber());
    	   String Password = randomAlphaNumeric();
    	   repage.setPassword(Password);
    	   
    	   repage.setcnfPassword(Password);
    	   repage.setPrivicyPolicy();
    	   repage.clickContinue();
    	   
    	   logger.info("Validating Expected Message");
    	   String cnfmsg = repage.getConfirmationMsg();
    	   
    	   if(cnfmsg.equals("Your Account Has Been Created!"))
    	   {
    		   Assert.assertTrue(true);
    	   }
    	   else
    	   {
    		   logger.error("Test Failed");
    		   logger.debug("Debug Logs");
    		   Assert.fail();
    	   }
    	   }
   
    	   
    	   catch(Exception e)
    	   {
    		   Assert.fail();
    	   }
    	   
    	   logger.info("Finished AccoutRegistration Test");
    	   }

        
}




