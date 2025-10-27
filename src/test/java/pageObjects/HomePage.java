package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage  
{
	//Constructor
	public HomePage(WebDriver d) 
	{
		super(d);
	}
	
	//Locator
	@FindBy(xpath="//span[text()=\"My Account\"]") WebElement account;
	@FindBy(xpath="//a[text()='Register']") WebElement register;
	@FindBy(xpath="//a[text()='Login']") WebElement login;
	
	//Action Methods
	public void accountsOption()
	{
		account.click();
	}
	
	public void registerClick()
	{
		register.click();
	}
	
	public void clickLogin()
	{
		login.click();
	}
	
	}
