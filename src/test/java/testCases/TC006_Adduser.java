package testCases;

import org.testng.annotations.Test;

import PageObjects.AdduserPage;
import PageObjects.AdministrationPage;
import PageObjects.SignInpage;
import PageObjects.UserPage;
import testBase.BaseTest;

public class TC006_Adduser extends BaseTest {
	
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
		
		AdduserPage addp= new AdduserPage(driver);
		addp.adduser();
		addp.fname("rakhi");
		addp.mname("M");
		addp.lname("nambiar");
		addp.Email("rakhi@gmail.com");
		addp.dropdown();
		addp.search("India");
		addp.select();
		addp.mobnumber("8887987907");
		addp.languagedropdown();
		addp.language();
		addp.orgdropdown();
		addp.selectorg();
		addp.userselection();
		addp.clicksave();
		addp.userinfo();
		
		
		
		
	}

}
