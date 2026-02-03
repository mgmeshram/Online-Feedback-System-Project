package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ManageLoginPage {
	WebDriver driver;
	
	// manage student login
	By MLogin = By.xpath("(//*[@href=\"#\" and @class=\"drop\"])[3]");
	By MSlogin = By.xpath("//*[@href=\"/feedbackSystem/login/assign/centerAssignloginstudent\"]");
	By Alogin = By.xpath("//*[text()=\"Allow Login\"]");
	By Submit = By.xpath("//*[@type=\"submit\" and @onclick=\"return chkStudent()\"]");
	
	
	public ManageLoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void mStudentLogin() {
		driver.findElement(MLogin).click();
		driver.findElement(MSlogin).click();
		driver.findElement(Alogin).click();
		driver.findElement(Submit).click();
		
	}

}
