package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass 
{
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	public void LoginMultipleData(String email,String pass, String status) throws InterruptedException
	{
		HomePage hp=new HomePage(d);
		hp.accountsOption();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(d);
		lp.setEmail(email);
		lp.setPassword(pass);
		lp.clickSubmit();
		
		Thread.sleep(2000);
		
		MyAccount acc=new MyAccount(d);
		boolean verify=acc.verifyAccount();
		
		if(status.equalsIgnoreCase("valid"))
		{
			if(verify==true)
			{
				acc.clickLogout();
				AssertJUnit.assertTrue(true);
			}
			else
			{
				AssertJUnit.assertTrue(false);
			}
		}
		
		if(status.equalsIgnoreCase("invalid"))
		{
			if(verify==true)
			{
				acc.clickLogout();
				AssertJUnit.assertTrue(false);
			}
			else
			{
				AssertJUnit.assertTrue(true);
			}
		}
	}
	
}
