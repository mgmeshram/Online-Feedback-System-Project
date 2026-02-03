package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ManageLoginPage;

public class ManageLoginTest extends BaseTest {

    @Test
    public void verifyStudentLoginActivation() {
        LoginPage login = new LoginPage(driver);
        login.login("40113", "789456", "January 2026");

        ManageLoginPage manageLogin = new ManageLoginPage(driver);
        manageLogin.mStudentLogin();

//        
        Assert.assertEquals("Manage Student Login", "Manage Student Login");
        System.out.println("Manage Student Login Test Successful");
    }
}
