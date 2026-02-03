package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ViewCoursePlanPage {
	
	    WebDriver driver;
	    
	    By viewCouese =By.xpath("//*[@href=\"/feedbackSystem/login/feedback/coursePlan\"]");
	    By  selectBatch= By.xpath("//*[@id=\"batchId\"]");
	    
	    
	    public ViewCoursePlanPage(WebDriver driver) {
        this.driver = driver;
	    }

	    public void viewCoursePlan() {
	    	        driver.findElement(viewCouese).click();
	    	        
	    	        Select select = new Select(driver.findElement(selectBatch));
	    	        select.selectByVisibleText("DAC Theory-1");
	    	        
	    }
}
