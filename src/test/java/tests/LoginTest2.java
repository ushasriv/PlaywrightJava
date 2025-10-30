package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest{

	@Test
	public void loginTest1() {
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);
		
		test.info("navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/");
		
		test.info("entering username textbox");
		loginPage.addUsername("Admin");
		
		test.info("entering password textbox");
		loginPage.addPassword("admin123");
		
		test.info("clicking login button");
		loginPage.clickLogin();
		
		test.info("checking homepage");
		homePage.clickTimeLink();
		
		test.info("completed");
	}
	
	@Test()
	public void loginTest2() {
		
		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
	}
	
	@Test
	public void loginTest3() {
		LoginPage loginPage = new LoginPage(page);
//		HomePage homePage = new HomePage(page);
		
		test.info("navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/");
		
		test.info("entering username textbox");
		loginPage.addUsername("Admin");
		
		test.info("entering password textbox");
		loginPage.addPassword("admin123");
		
		test.info("clicking login button");
		loginPage.clickLogin();
		
//		test.info("checking homepage");
//		homePage.clickTimeLink();
		
		test.info("completed");
	}
}
