package test;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ResheduleFeedback;

public class ResheduleFeedbackTest extends BaseTest {
	
	@Test
    public void resheduleFeedback() {
        LoginPage login = new LoginPage(driver);
        login.login("40113", "789456", "January 2026");
        
        ResheduleFeedback reshedule = new ResheduleFeedback(driver);
        reshedule.resheduleFeedback();
        System.out.println("Reshedule Feedback Test Successful");

	}
}
