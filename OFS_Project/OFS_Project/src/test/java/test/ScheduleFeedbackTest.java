package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ScheduleFeedbackPage;

public class ScheduleFeedbackTest extends BaseTest {

    @Test
    public void verifyScheduleFeedback()  {
        LoginPage login = new LoginPage(driver);
        login.login("40113", "789456", "January 2026");

        ScheduleFeedbackPage feedback = new ScheduleFeedbackPage(driver);
        feedback.scheduleFeedback();

        Assert.assertTrue(
                driver.getPageSource().contains("Feedback"),
                "Feedback scheduling failed"
        );
        System.out.println("Schedule Feedback Test Successful");
    }
}
