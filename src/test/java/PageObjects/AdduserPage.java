package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdduserPage extends BasePage {
	
	public AdduserPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//a[normalize-space()='Add new user']")
	WebElement lnkadduser;
	


    @FindBy(xpath = "//input[@data-e2e='input-first-name']")
    WebElement lnkname;
    
@FindBy(xpath="//input[@data-e2e='input-middle-name']")
WebElement lnkmiddlename;


@FindBy(xpath="//input[@data-e2e='input-last-name']")
WebElement lnklastname;

@FindBy(xpath = "//input[@data-e2e='input-email']" )
WebElement lnkemail;

@FindBy(xpath="//button[@title='Phone']")
WebElement lnkdropdown;

@FindBy(xpath = "//input[@placeholder='Search for countries']")
WebElement lnksearch;

@FindBy(xpath="//span[contains(@class,'phone-code-text') and normalize-space()='+91']")
WebElement lnkselect;

@FindBy(xpath="//input[@placeholder='Example: 81234 56789']")
WebElement lnknumber;

@FindBy(xpath ="//span[contains(@class, 'pr-3')]")
WebElement lnklangdropdown;

@FindBy(xpath="//span[normalize-space()='English (English)']")
WebElement lnklanguage;

@FindBy(xpath = "//input[contains(@class,'pr-5')]")
WebElement lnksorganizationdrpdwn;

@FindBy(xpath="//span[normalize-space()='CM5 Standalone Parent Merchant']")
WebElement lnkselectorg;


@FindBy(xpath="//span[normalize-space()='Merchant User']")
WebElement lnkuserselection;


@FindBy(xpath="//span[normalize-space()='Save']")
WebElement lnksave;

@FindBy(xpath="//h2[normalize-space()='General information']")
WebElement lnkusrinfo;


	public void adduser()
	{
		lnkadduser.click();
	}
	
	public void fname(String firstname)
	{
		lnkname.sendKeys(firstname);
	}
	
	public void mname(String middlename)
	{
		lnkmiddlename.sendKeys(middlename);
	}
	public void lname(String lastname)
	{
		lnklastname.sendKeys(lastname);
	}
	
	public void Email(String email)
	{
		lnkemail.sendKeys(email);
	}
	public void dropdown()
	{
		lnkdropdown.click();
	}
	
	public void search(String text)
	{
		lnksearch.sendKeys(text);
	}
	
	public void select()
	{
		lnkselect.click();
	}
	public void mobnumber(String number)
	{
		lnknumber.sendKeys(number);
	}
	public void languagedropdown()
	{
		lnklangdropdown.click();
	}
	public void language()
	{
		
		lnklanguage.click();
	}
	
	public void orgdropdown()
	{
		lnksorganizationdrpdwn.click();
	}
	
	public void selectorg()
	{
		lnkselectorg.click();
	}
	
	public void userselection()
	{
		lnkuserselection.click();
	}
	
	public void clicksave() 
	{
		
		lnksave.click();
	}
	
	public void userinfo()
	{
		lnkusrinfo.isDisplayed();
	}
	

}
