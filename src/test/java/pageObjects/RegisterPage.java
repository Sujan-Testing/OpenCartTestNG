package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class RegisterPage extends BasePage
{

	public RegisterPage(WebDriver d) {
		super(d);
	}
	
	//Locators
	@FindBy(css="input[name='firstname']") WebElement txt_firstname;
	@FindBy(css="input[name='lastname']") WebElement txt_lastname;
	@FindBy(css="input[name='email']") WebElement txt_email;
	@FindBy(css="input[name='telephone']") WebElement txt_telephn;
	@FindBy(css="input[name='password']") WebElement txt_pass;
	@FindBy(css="input[name='confirm']") WebElement txt_cnfrm;
	@FindBy(css="input[type='checkbox']") WebElement chk_agree;
	@FindBy(css="input[type='submit']") WebElement btn_submit;
	@FindBy(xpath="//h1[text()='Your Account Has Been Created!']") WebElement msgConfirmation;
	
	
	//Action method
	public void setFirstName(String name)
	{
		txt_firstname.sendKeys(name);
	}
	
	public void setLastName(String lastname)
	{
		txt_lastname.sendKeys(lastname);
	}
	
	public void setEmail(String email)
	{
		txt_email.sendKeys(email);
	}
	
	public void setPhone(String number)
	{
		txt_telephn.sendKeys(number);
	}
	
	public void setPassword(String pass)
	{
		txt_pass.sendKeys(pass);
	}
	
	public void setConfirmPassword(String confrim)
	{
		txt_cnfrm.sendKeys(confrim);
	}
	
	public void clickCheckbox()
	{
		boolean b=chk_agree.isEnabled();
		if(b==true)
		{
			chk_agree.click();
			Assert.assertTrue(chk_agree.isEnabled());
		}
		else
		{
			Assert.fail();
		}
	}
	
	public void clickSubmit()
	{
		btn_submit.click();
	}
	
	
	public String verifyMessage()
	{
		try {
		String msg=msgConfirmation.getText();
		return msg;
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}
}