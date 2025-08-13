package testCases;

import org.testng.annotations.Test;

import PageObjects.AdministrationPage;
import PageObjects.SignInpage;
import PageObjects.UserPage;
import testBase.BaseTest;

public class TC005_Userpage extends BaseTest {
	
	@Test
	public void userpage()
	{
		SignInpage si= new SignInpage(driver);
		si.clicksignin();
		si.username(p.getProperty("username"));
		si.password(p.getProperty("password"));
		si.clicksignin();
		
		AdministrationPage ap = new AdministrationPage(driver);
		ap.clickadministration();
		
		UserPage up = new UserPage(driver);
		
		up.clickuser();
		
		up.logocheck();
		
		
		
		
	}

}
