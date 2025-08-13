package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashBoard extends BasePage{
	
	public WebDriver driver;
	
	public DashBoard(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
	}
	
	
	
	@FindBy(xpath = "//h1[normalize-space()='Welcome, CM5P QA Onboarding Test!']")
	WebElement lnkheader;
	

	
	public String header()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(lnkheader));
		return(lnkheader.getText());
	}

}
