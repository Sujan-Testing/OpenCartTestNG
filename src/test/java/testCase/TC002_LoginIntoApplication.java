package testCase;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;

public class TC002_LoginIntoApplication extends BaseClass{
	
	@Test(groups= {"regression","master"})
	public void LoginPage() throws InterruptedException
	{
		HomePage hp=new HomePage(d);
		hp.accountsOption();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(d);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickSubmit();
		
		try
		{
		MyAccount acc=new MyAccount(d);
		boolean check=acc.verifyAccount();
		AssertJUnit.assertEquals(check,true);
		Thread.sleep(2000);
		}
		catch(Exception e)
		{
			System.out.println("Account login failed------incorrect data");
			Assert.fail();
		}
	}
	
	

}
