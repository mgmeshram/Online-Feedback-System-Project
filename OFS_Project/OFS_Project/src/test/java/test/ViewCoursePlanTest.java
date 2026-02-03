package test;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ViewCoursePlanPage;

public class ViewCoursePlanTest extends BaseTest {
	
	@Test
	public void viewCoursePlanTest() {
		LoginPage login = new LoginPage(driver);
		login.login("40113", "789456", "January 2026");
		
		ViewCoursePlanPage view=new ViewCoursePlanPage(driver);
		view.viewCoursePlan();
		System.out.println("View Course Plan Test Successful");
	}

}
