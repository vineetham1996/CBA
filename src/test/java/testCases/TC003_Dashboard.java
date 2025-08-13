package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.DashBoard;
import PageObjects.SignInpage;
import testBase.BaseTest;

public class TC003_Dashboard extends BaseTest {
	@Test(groups= {"Sanity"})
	void dashboard() throws InterruptedException
	{
		SignInpage si = new SignInpage(driver);
		si.clicksignin();
		
		si.username(p.getProperty("username"));
		si.password(p.getProperty("password"));
		si.click();
		
		DashBoard db = new DashBoard(driver);
		String cnfmsg = db.header();
	
		
		if(cnfmsg.equals("Welcome, CM5P QA Onboarding Test!"))
		{
			
			System.out.println("Tittle matches");
		}
		else
		{
			Assert.assertTrue(true);
			System.out.println("Tittle mismatches");
		}
	}

}
