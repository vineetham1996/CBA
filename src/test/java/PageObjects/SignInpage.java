package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignInpage extends BasePage {
	
	
	
	public SignInpage(WebDriver driver)
	{
		super(driver);
	}

	
	
	
	@FindBy(xpath = "//button[@class='button is-primary'][normalize-space()='Sign In']")
	WebElement lnksignin;
	
	@FindBy(xpath = "//input[@data-e2e='textControl-input']")
	WebElement lnkusrname;
	
	@FindBy(xpath ="//input[@type='password']")
	WebElement lnkpswd;
	
	@FindBy(xpath ="//button[normalize-space()='Sign In']")
	WebElement lnkclick;
	


	/*
	
	public void clicksignin()
	{
		lnksignin.click();
	}
	
	public void username(String username)
	{
		lnkusrname.sendKeys(username);
	}
	
	public void password(String password)
	{
		lnkpswd.sendKeys(password);
	}
	
	public void click()
	{
		lnkclick.click();
	} 
	
	*/

    public void clicksignin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(lnksignin)).click();
    }

    public void username(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(lnkusrname));
        lnkusrname.clear();
        lnkusrname.sendKeys(username);
    }

    public void password(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(lnkpswd));
        lnkpswd.clear();
        lnkpswd.sendKeys(password);
    }

    public void click() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(lnkclick)).click();
    }
	
	
	

}
