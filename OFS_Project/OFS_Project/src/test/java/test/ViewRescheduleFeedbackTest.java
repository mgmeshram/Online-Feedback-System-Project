package test;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ViewRescheduleFeedbackPage;

public class ViewRescheduleFeedbackTest  extends BaseTest {
	
	@Test
	public void viewRescheduleFeedbackTest() throws InterruptedException {
	LoginPage login = new LoginPage(driver);
	login.login("40113", "789456", "January 2026");
	
	ViewRescheduleFeedbackPage view = new ViewRescheduleFeedbackPage(driver);
	view.viewRFeedback();
	System.out.println("View Reschedule Feedback Test Successful");
	}

}
