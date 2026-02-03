package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScheduleFeedbackPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	By feedbackShedule = By.xpath("(//*[@class=\"drop\"])[5]");
	By ScheduleFeedback = By.xpath("//*[@href=\"/feedbackSystem/login/feedback/schedule\"]");
	By Sbatch = By.xpath("//*[@id=\"batchId\"]");
	By Module = By.id("moduleId");
	By faculty = By.id("facultyId");
	By dt = By.xpath("//input[@type=\"date\" and @id=\"dt\"]");
	By SheduleBtn = By.xpath("//*[@id=\"sch\"]");
	By SelectBt =By.xpath("//input[@id=\"selector\" and @type=\"checkbox\"]");
	By SFeedback = By.xpath("//input[@value=\"2\" and @type=\"checkbox\" and @class=\"schFeedbackChk\"]");
	By Submit =By.xpath("//input[@type=\"button\" and @id=\"submitFeedbackBtn\"]");
	
	
	public ScheduleFeedbackPage(WebDriver driver) {
        this.driver = driver;
        this.wait= new WebDriverWait(driver, Duration.ofSeconds(20));
    }
	
	

	public void scheduleFeedback() {
		try{
		// TODO Auto-generated method stub
		driver.findElement(feedbackShedule).click();
		driver.findElement(ScheduleFeedback).click();
		
		//dropdown1
		wait.until(d -> driver.findElement(Sbatch).isEnabled());
		Select select1 = new Select(driver.findElement(Sbatch));
		wait.until(d -> select1.getOptions().size() > 1);
		select1.selectByVisibleText("SubBatch-3");
		
		//dropdown2
		wait.until(d -> driver.findElement(Module).isEnabled());
		Select select2 = new Select(driver.findElement(Module));
		wait.until(d -> select2.getOptions().size() > 1);
		select2.selectByVisibleText("Programming Concepts");
		
		//dropdown3
		wait.until(d -> driver.findElement(faculty).isEnabled());
		Select select3 = new Select(driver.findElement(faculty));
		wait.until(d -> select3.getOptions().size() > 1);
		select3.selectByVisibleText("Manoj Tiwari");
		
		//date
		wait.until(d -> driver.findElement(dt).isEnabled());
		driver.findElement(dt).click();
		
		wait.until(d -> driver.findElement(dt).isDisplayed());
		driver.findElement(dt).clear();
		
		wait.until(d -> driver.findElement(dt).isEnabled());
		driver.findElement(dt).sendKeys("2026-02-10");
	
		// Clicking on Schedule Button
		wait.until(d -> driver.findElement(SheduleBtn).isEnabled());
		driver.findElement(SelectBt).click();
		Thread.sleep(2000);
		
		wait.until(d -> driver.findElement(SFeedback).isEnabled());
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@class='schFeedbackChk']"))).click();
//		driver.findElement(SFeedback).click();
		
		
		//clicking on submit to schedule feedback
//		wait.until(d -> driver.findElement(SheduleBtn).isEnabled());
//		driver.findElement(SheduleBtn).click();
//		
		
	} catch (Exception e) {
		e.printStackTrace();
		e.getLocalizedMessage();
	}
		
		
	}



	

}
