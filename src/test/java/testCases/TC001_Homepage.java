package testCases;

import org.testng.annotations.Test;

import PageObjects.HomePage;
import testBase.BaseTest;


public class TC001_Homepage extends BaseTest {


	@Test(groups = {"Sanity"})
	public void Homepage()
	{
		HomePage hp = new HomePage(driver);
		hp.checklogo();
		logger.info("Home page Execution");
	}

}
