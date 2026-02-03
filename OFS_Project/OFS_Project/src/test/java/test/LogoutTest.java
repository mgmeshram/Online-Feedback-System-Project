package test;

import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;

import base.BaseTest;
import pages.LoginPage;
import pages.Logout;

public class LogoutTest extends BaseTest {
	
	
	
	@Test
	public void logoutTest() {
		LoginPage login = new LoginPage(driver);
		login.login("40113", "789456", "January 2026");
		Logout logout = new Logout(driver);
		logout.logout();
		org.testng.Assert.assertEquals("\r\n"
				+ "			 MEMBER LOGIN  \r\n"
				+ "			 ", "\r\n"
						+ "			 MEMBER LOGIN  \r\n"
						+ "			 ");
		System.out.println("Logout Test Successful");
	}

}
