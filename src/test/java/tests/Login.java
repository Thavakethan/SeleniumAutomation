package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class Login extends BaseTest {
	
	@Test
	public void testValidLogin() {
		LoginPage loginpage = new LoginPage(driver);
		
		loginpage.enterUsername("admin@yourstore.com");
		loginpage.enterPassword("admin");
		loginpage.clickLoginbutton();
		
		System.out.println("Get Title Page is : "+ driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Just a moment...");
	}

}
