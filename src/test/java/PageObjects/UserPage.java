package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserPage extends BasePage {
	
	public UserPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//a[normalize-space()='Users']")
	WebElement lnkuser;
	
	@FindBy(xpath = "//h1[normalize-space()='Users']")
	WebElement lnkusrlogo;
	
	public void clickuser()
	{
		lnkuser.click();
	}

	public void logocheck()
	{
		String u =lnkusrlogo.getText();
		
	}
}
