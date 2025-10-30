package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTest extends BaseTest{

	@Test
	public void verify_title()
	{
		page.navigate("https://www.google.com/");
		//cookie
		if(page.isVisible("button:has-text('Accept all')")) {
			page.click("button:has-text('Accept all')");
		}
		
		System.out.println("Page title: "+page.title());
	}
	
//	public static void main(String[] args) {
//		
//		try(Playwright playwright = Playwright.create()){
//			
//			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//			Page page = browser.newPage();
//			page.navigate("https://www.google.com/");
//			
//			System.out.println("Page title is: "+page.title());
//			browser.close();
//			
//		}
//	}
}
