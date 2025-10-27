package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{

	public LoginPage(WebDriver d) 
	{
		super(d);
	}
	
	//Locator
	@FindBy(xpath="//input[@name='email']") WebElement txt_email;
	@FindBy(xpath="//input[@name='password']") WebElement txt_password;
	@FindBy(xpath="//input[@type='submit']") WebElement btn_submit;
	
	//Action methods
	public void setEmail(String email)
	{
		txt_email.sendKeys(email);
	}
	
	public void setPassword(String pass)
	{
		txt_password.sendKeys(pass);
	}
	
	public void clickSubmit()
	{
		btn_submit.click();
	}
	
}
