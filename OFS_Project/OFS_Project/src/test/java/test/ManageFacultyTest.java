package test;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ManageFacultyPage;

public class ManageFacultyTest extends BaseTest {
	
		@Test
		public void ManageBatchesPageTest() {
			
			LoginPage login = new LoginPage(driver);
			login.login("40113", "789456", "January 2026");
			
			
			ManageFacultyPage mpage= new ManageFacultyPage(driver);
			//mpage.addFaculty();
//			mpage.viewFaculty();
			
			mpage.assignFacultyToModule();
			System.out.println("Manage Batches Test Successful");
		}

}
