package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyaccountCBA extends BasePage{
	
	public WebDriver driver;
	
	public  MyaccountCBA(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//h2[normalize-space()='Account Information']")
	WebElement cbaaccinfo;
	
	@FindBy(xpath ="//div[@class='circle']")
	WebElement cbamyaccount;
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement cbalogout;
	
	
	
	public boolean myacctext()
	{
		try
		{
		return(cbaaccinfo.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void clickmyaccount()
	{
		cbamyaccount.click();
	}

	public void clicklogout()
	{
		cbalogout.click();
	}

	
}
