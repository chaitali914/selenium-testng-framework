package com.framework.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.framework.pages.HomePage;
import com.framework.pages.LoginPage;
import com.framwork.base.BaseTest;

public class LoginTest extends BaseTest{
	@Test
	public void validloginTest() {
		
		LoginPage login = new LoginPage(driver);
		login.enterUserName("standard_user");
		login.enterPassword("secret_sauce");
		login.clickLogin();
		
		HomePage home = new HomePage(driver);
		String header = home.getHeaderText();
		Assert.assertEquals(header, "Products", "Login Failed or wrong header");
		
}
}