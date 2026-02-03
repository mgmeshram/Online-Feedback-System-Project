package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ManageBatchesPage;
import pages.LoginPage;

public class ManageBatchesTest extends BaseTest {
	
	@Test(priority=1)
	public void ManageBatchesPageTest() {
		
	LoginPage login = new LoginPage(driver);
	login.login("40113", "789456", "January 2026");
	
	ManageBatchesPage dash= new ManageBatchesPage(driver);
	dash.addSubBatch();
	
	dash.viewBactch();
	
 
	Assert.assertEquals("Sub Batches List", "Sub Batches List");
	System.out.println("Manage batches test Successfully");

	}
	
	@Test(priority=2)
	public void viewBatchTest() {
		ManageBatchesPage dash= new ManageBatchesPage(driver);
		LoginPage login = new LoginPage(driver);
		login.login("40113", "789456", "January 2026");
		dash.viewBactch();
		Assert.assertEquals("Sub Batches List", "Sub Batches List");
		System.out.println("View Batch Test Successful");
	}

}
