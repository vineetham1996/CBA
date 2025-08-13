package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdministrationPage extends BasePage {
	
	public AdministrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//span[normalize-space()='Administration']")
	WebElement lnkadministration;
	
	public void clickadministration()
	{
		lnkadministration.click();
	}

}
