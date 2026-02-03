package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class StudentPage {

	WebDriver driver;
	
	//for add student
	By student =By.xpath("(//*[@href=\"#\" and @class=\"drop\"])[2]");
	By addStudent = By.xpath("//*[@href=\"/feedbackSystem/login/Reader/addCenterStudents\"]");
	By term1 = By.xpath("//*[@id=\"termId\" and @name=\"termNo\"]");
	By Finput = By.xpath("//input[@id=\"fileInput\" and @name=\"read\"]");
	By submitBtn = By.xpath("//input[@type=\"submit\" and @value=\"Submit\"]");
	
	//view student
	By viewStudent = By.xpath("//*[@href=\"/feedbackSystem/login/student/viewCenterStudent\"]");
	By TermNo1 = By.xpath("//*[@id=\"termId\"]");
	By checkselectall = By.xpath("//*[text()=\"  Select All\"]");
	By Active = By.xpath("//input[@value=\"Activate\"]");
	By Deactivate = By.xpath("//input[@value=\"Deactivate\"]");
	
	//Assign Student to Batch
	By AssignStudent = By.xpath("//*[@href=\"/feedbackSystem/login/student/viewAssignCenterStudent\"]");
	By TermNo2 =By.xpath("//*[@id=\"termId\" and @name=\"termId\"]");
	By sbatch = By.xpath("//*[@id=\"subBatch\" and @name=\"subBatch\"]");
	By sall =By.xpath("//*[text()=\"Select All\"]");
	By Abatch = By.xpath("//*[@type=\"submit\" and @value=\"Assign Batch\"]");
	
	public StudentPage(WebDriver driver) {
        this.driver = driver;
    }
	
	public void uploadstudent() {
		driver.findElement(student).click();
		driver.findElement(addStudent).click();
		
		Select select1 = new Select(driver.findElement(term1));
		select1.selectByVisibleText("Term 0");
		
		driver.findElement(Finput).sendKeys("C:\\Users\\USER\\OneDrive\\Desktop\\CADAC_Project\\documents\\data3.xls");
		driver.findElement(submitBtn).click();
		
		
	}
	
	public void viewStudentPage() {
		driver.findElement(student).click();
		driver.findElement(viewStudent).click();

		Select select2 = new Select(driver.findElement(TermNo1));
		select2.selectByVisibleText("Term 0");
		
		driver.findElement(checkselectall).click();
		driver.findElement(Active).click();
		driver.findElement(Deactivate).click();
	}
	
	public void assignStudentToBatch() {
		driver.findElement(student).click();
		driver.findElement(AssignStudent).click();

		Select select3 = new Select(driver.findElement(TermNo2));
		select3.selectByVisibleText("Term 0");
		
		Select select4 = new Select(driver.findElement(sbatch));
		select4.selectByVisibleText("SubBatch-4");
		
		driver.findElement(sall).click();
		driver.findElement(Abatch).click();
		
		
	}
}
