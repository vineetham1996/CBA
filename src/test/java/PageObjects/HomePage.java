package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//div[@aria-label='App Marketplace Logo']")
	WebElement lnklogo;
	
	
	public void checklogo()
	{
		lnklogo.isDisplayed();
	}
	

}
