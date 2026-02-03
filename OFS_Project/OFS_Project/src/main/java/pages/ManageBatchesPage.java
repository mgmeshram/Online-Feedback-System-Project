package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ManageBatchesPage {
	WebDriver driver;
	
	//for Adding Sub Batches
	By ManageBatches = By.xpath("//*[@id=\"nav\"]/li[1]/a");
	By AddSubBatches = By.xpath("//*[@href='/feedbackSystem/login/subBatches/addCenterSubBatch']");
	By Term1 = By.xpath("//*[@id=\"termId\"]");
	By sechduleSession= By.xpath("//*[@name=\"schId\"]");
	By SubBatchName= By.xpath("//*[@name=\"subBatchName\"]");
	By SubBatchNo= By.xpath("//*[@name=\"subBatchNo\"]");
	By submit= By.xpath("//*[@type=\"submit\" and @value=\"Submit\"]");
	
	String term0="Term 0";
	String theory="theory";
	
	//for View Batches
	By ViewSubBatches =By.xpath("//*[@href=\"/feedbackSystem/login/subBatches/listCenterSubBatch\"]");
	By Term2 = By.xpath("//*[@id=\"termId\"]");

	public ManageBatchesPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void addSubBatch() {
		driver.findElement(ManageBatches).click();
		driver.findElement(AddSubBatches).click();
		Select termSelect = new Select(driver.findElement(Term1));
		termSelect.selectByVisibleText(term0);
		
		Select schSelect = new Select(driver.findElement(sechduleSession));
		schSelect.selectByVisibleText(theory);
		
		driver.findElement(SubBatchName).sendKeys("SubBatch");
		driver.findElement(SubBatchNo).sendKeys("1");
		driver.findElement(submit).click();
	}
	
	public void viewBactch() {
		driver.findElement(ManageBatches).click();
		driver.findElement(ViewSubBatches).click();
		Select termSelect = new Select(driver.findElement(Term2));
		termSelect.selectByVisibleText(term0);
		Select schSelect = new Select(driver.findElement(sechduleSession));
		schSelect.selectByVisibleText(theory);
		
	}

}
