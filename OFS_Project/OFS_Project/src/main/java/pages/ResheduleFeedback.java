
package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class ResheduleFeedback {

    WebDriver driver;
    WebDriverWait wait;

    By feedbackSchedule = By.xpath("(//*[@class='drop'])[5]");
    By rsFeedback = By.xpath("//*[@href='/feedbackSystem/login/feedback/reschedule']");
    By reason = By.id("mytextarea");

    By courseType = By.xpath("//*[@id=\"courseTypeId\"]");
    By course     = By.id("courseId");
    By subBatch   = By.xpath("//*[@id=\"batchId\"]"); 
    By module     = By.xpath("//*[@id=\"moduleId\"]");
    By sessionId  = By.id("sessionId");      
    By resDate    = By.xpath("//*[@id=\"date\"]");
    By addBtn     = By.id("sch");

    public ResheduleFeedback(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void resheduleFeedback() {
    	try {

        driver.findElement(feedbackSchedule).click();
        driver.findElement(rsFeedback).click();

        driver.findElement(reason)
              .sendKeys("Requesting to reschedule due to unforeseen circumstances.");

        // Course Type
        wait.until(ExpectedConditions.elementToBeClickable(courseType));
        Select ct = new Select(driver.findElement(courseType));
        wait.until(d -> ct.getOptions().size() > 1);
        ct.selectByVisibleText("Certificate Courses");

        // Course
        wait.until(ExpectedConditions.elementToBeClickable(course));
        Select c = new Select(driver.findElement(course));
        wait.until(d -> c.getOptions().size() > 1);
        c.selectByVisibleText("CCST Project Test Course 1");

        // Sub Batch
        wait.until(ExpectedConditions.elementToBeClickable(subBatch));
        Select sb = new Select(driver.findElement(subBatch));
        wait.until(d -> sb.getOptions().size() > 1);
        sb.selectByVisibleText("Theory1");
        
        // Module
        wait.until(ExpectedConditions.elementToBeClickable(module));
        Select m = new Select(driver.findElement(module));
        wait.until(d -> m.getOptions().size() > 1);
        m.selectByVisibleText("Programming Concepts");

       // Session ID
        wait.until(ExpectedConditions.elementToBeClickable(sessionId));
        Select s = new Select(driver.findElement(sessionId));
        wait.until(d -> s.getOptions().size() > 1);
        s.selectByVisibleText("3");

        // Date
        wait.until(ExpectedConditions.elementToBeClickable(resDate));
        driver.findElement(resDate).clear();
        wait.until(ExpectedConditions.elementToBeClickable(resDate));
        driver.findElement(resDate).sendKeys("2026-02-10");

        //driver.findElement(addBtn).click();	
    	} catch (Exception e) {
		e.printStackTrace();
		e.getMessage();
	
    	}
    }
}

