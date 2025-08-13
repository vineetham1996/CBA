package testCases;

import org.testng.annotations.Test;

import PageObjects.SignInpage;
import testBase.BaseTest;

public class TC002_Signinpage extends BaseTest {
	
	@Test(groups= {"Sanity","Regression"})
	public void Signinpage()
	{
		SignInpage si = new SignInpage(driver);
		si.clicksignin();
		
		si.username(p.getProperty("username"));
		si.password(p.getProperty("password"));
		si.click();
	
		
	}

}
