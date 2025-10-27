package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage
{

	public MyAccount(WebDriver d)
	{
		super(d);
	}
	
	//Locator
	@FindBy(xpath="//h2[text()='My Account']") WebElement txt_acc;
	@FindBy(xpath="//a[text()='Logout']") List<WebElement> logout;
	
	//Action Methods
	public boolean verifyAccount()
	{
		boolean t=txt_acc.isDisplayed();
		return t;
	}
	
	public void clickLogout()
	{
		logout.get(1).click();
	}
}
