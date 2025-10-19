package testCases;

import java.time.Duration;
import testBase.BaseClass;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass{

    @Test(groups= {"Regression","Master"})
    public void verify_account_registration() {
    	
    	
    	try 
    	{
    		logger.info("***Starting TC001_AccountRegistrationTest****");
            HomePage hp = new HomePage(driver);
            logger.info("***Click on My Account link****");
            hp.clickMyAccount();
            
            logger.info("***Click on My Registration link****");
            hp.clickRegister();

            AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
            logger.info("***Providing all the details****");
            regpage.setFirstName(randomString().toUpperCase());
            regpage.setLastName(randomString().toUpperCase());
            regpage.setEmail(randomString()+"@gmail.com");
           // regpage.setTelephone(randomNumber());

            //String password = randomAlphaNumeric();
            regpage.setPassword(randomNumber());
            //regpage.setConfirmPassword("xyz12345");

            regpage.setPrivacyPolicy();
            regpage.clickContinue();
            
            logger.info("***Validation the message****");
            String confmsg = regpage.getConfirmationMsg();
            Assert.assertEquals(confmsg, "Your Account Has Been Created!");
            
        /*    if(confmsg.equals("Your Account Has Been Created!!!"))
            {
            	Assert.assertTrue(true);
            }
            else
            {
            	
        		//Assert.assertTrue(false);
            }
            */
    	}
    	catch(Exception e)
    	{
    		logger.error("Test failed...");;
    		logger.debug("Debug logs");
    		System.out.println(e.getMessage());
    		Assert.fail();
    	}
    	logger.info("***Finished with TC001_AccountRegistrationTest****");
    }
    
    
}