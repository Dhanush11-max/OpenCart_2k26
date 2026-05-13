package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseTest.BaseClass;
import pageObjects.AccountResistrationPage;
import pageObjects.HomePage;

public class TC001_AccountResistrationTest extends BaseClass {

	@Test(groups={"Master","Regression"})
	public void verify_ccount_resistration() {
		
		logger.info("***** Starting TC001_AccountResistrationTest *****");
		
		try {
		HomePage hp = new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("***** Clicked on My Account Link *****");
		
		hp.clickResister();
		logger.info("***** Clicked on My Resister Link *****");
		
		AccountResistrationPage regpage = new AccountResistrationPage(driver);
		
		logger.info("***** Providing customer details... *****");
		regpage.setFirstname(randomString().toUpperCase());
		regpage.setLastname(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTeliphone(randomNumber());
		
		// PW and ConfirmPW should be same there for we 1st run the method once and store it into String and then pass to the setPW and ConfPW methods
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("***** Validating expected msg... *****");
		String confmsg=regpage.getConfirmationMsg();
		
		if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed...");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confmsg, "Your Account Has Been Created!!!");
		}
		catch(Exception e){
			Assert.fail();
		}
		logger.info("***** Finished TC001_AccountResistrationTest *****");
	}
}
