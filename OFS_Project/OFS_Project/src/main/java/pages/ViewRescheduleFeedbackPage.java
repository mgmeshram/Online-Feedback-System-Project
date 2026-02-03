package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ViewRescheduleFeedbackPage {
	
	WebDriver driver;
	private WebDriverWait wait;
	
	By Refeed = By.xpath("( //*[@href=\"#\" and @class=\"drop\"])[5]");
	By vRFeed = By.xpath(" //*[@href=\"/feedbackSystem/login/feedbackReschdule/viewFeedbackReschdule\"]");
	By cType =By.xpath("//*[@id=\"courseTypeId\"]");
	By course= By.xpath("//*[@id=\"courseId\"]");
	By Batch= By.xpath("//*[@id=\"batchId\"]");

	
	
	public ViewRescheduleFeedbackPage(WebDriver driver) {
		this.driver = driver;
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	 public void viewRFeedback() throws InterruptedException  {
		 driver.findElement(Refeed).click();
		 wait.until(driver -> driver.findElement(vRFeed).isDisplayed());
		 
		 driver.findElement(vRFeed).click();
		 
		 wait.until(driver -> driver.findElement(cType).isDisplayed());
		 Select select = new Select(driver.findElement(cType));
		 wait.until(driver -> select.getOptions().size() > 1);
		 select.selectByVisibleText("Certificate Courses");
		 
		 
		 wait.until(driver -> driver.findElement(course).isDisplayed());
		 Select select1 = new Select(driver.findElement(course));
		 wait.until(driver -> select1.getOptions().size() > 1);
		 select1.selectByVisibleText("CCST Project Test Course 1");
		 
		 wait.until(driver -> driver.findElement(Batch).isDisplayed());
		 Select select2 = new Select(driver.findElement(Batch));
		 wait.until(driver -> select2.getOptions().size() > 1);
		 select2.selectByVisibleText("January 2026");
		 Thread.sleep(8000);
	 }
	
}
