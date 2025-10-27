package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC001_RegisterIntoApplication extends BaseClass {
	
	@Test(groups= {"sanity","master"})
	public void registerPage() throws InterruptedException
	{
		HomePage hp=new HomePage(d);
		hp.accountsOption();
		Thread.sleep(1000);
		hp.registerClick();
		Thread.sleep(2000);
		
		logger.info("******  TC001_Register Page ********");
		RegisterPage rp=new RegisterPage(d);
		rp.setFirstName(getRandomString());
		rp.setLastName(getRandomString());
		rp.setEmail(getRandomString()+"@gmail.com");
		//rp.setEmail("abc@gmail.com");
		rp.setPhone(getRandomNumbers());
		rp.setPassword("Admin123");
		rp.setConfirmPassword("Admin123");
		rp.clickCheckbox();
		rp.clickSubmit();
		
		Thread.sleep(1000);
		System.out.println("Message Start");
		String msg=rp.verifyMessage();
		if(msg.contains("Your Account Has Been Created!"))
		{
			AssertJUnit.assertTrue(true);
		}
		else
		{
			AssertJUnit.assertTrue(false);
		}
	}

}
