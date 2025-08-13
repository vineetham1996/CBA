package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.MyaccountCBA;
import PageObjects.SignInpage;
import Utility.Dataproviders;
import testBase.BaseTest;

public class TC004_datadriven extends BaseTest{
	
	@Test(dataProvider="LoginData",dataProviderClass=Dataproviders.class,groups="DataDriven")
	public void datatest(String username,String password ,String result) throws InterruptedException
	{
		
		logger.info("starting the test case for datadriven");
		
		try
		{
			
		
		SignInpage si = new SignInpage(driver);
		si.clicksignin();
		si.username(username);
		si.password(password);
		si.click();
		
		MyaccountCBA my = new MyaccountCBA(driver);
		boolean page = my.myacctext();
		
		
		if(result.equalsIgnoreCase("valid"))
		{
			if(page==true)
			{
				my.clickmyaccount();
				my.clicklogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
			
		}
		if(result.equalsIgnoreCase("invalid"))
		{
			if(page==true)
			{
				my.clickmyaccount();
				my.clicklogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}
		catch(Exception e)
		{
			e.printStackTrace();  // print in console
		    Assert.fail(e.getMessage()); // show actual error in report
		}
		Thread.sleep(3000);
		
	}

}
