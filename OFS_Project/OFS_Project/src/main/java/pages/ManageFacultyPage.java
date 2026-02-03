package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ManageFacultyPage {
	WebDriver driver;
	
	//add faculty
	By mFaculty = By.xpath("(//*[@href=\"#\" and @class=\"drop\"])[4]");
	By afaculty = By.xpath("//*[@href=\"/feedbackSystem/login/faculty/addFaculty\"]");
	By fname = By.xpath("//*[@id=\"facultyName\"]");
	By email = By.xpath("//*[@id=\"emailId\"]");
	By exp = By.xpath("//*[@id=\"experience\"]");
	By address = By.xpath("//*[@id=\"address\"]");
	By qulification = By.xpath("//*[@id=\"qualification\"]");
	By mno = By.xpath("//*[@id=\"phoneNo\"]");
	By skill = By.xpath("//*[@id=\"skillsSet\"]");
	By add = By.xpath("//*[@type=\"submit\" and @value=\"Add\"]");
	
	
	//View Faculty 
	By vfaculty = By.xpath("//*[@href=\"/feedbackSystem/login/faculty/viewFaculty\"]");
	By checckbox = By.xpath("/html/body/table/tbody/tr[3]/td/div/center/form/table/tbody/tr[3]/td[7]/input[1]");
	By activate = By.xpath("//*[text()=\"Activate\"]");
	By deactivate = By.xpath("//*[text()=\"Deactivate\"]");
	
	//assign faculty to module
	By asfaculty = By.xpath("//*[@href=\"/feedbackSystem/login/faculty/assign_faculty\"]");
	By faculty = By.xpath("//*[@id=\"facultyId\"]");
	By course = By.xpath("(//*[@id=\"courseId\"])[2]");
	By assign = By.xpath("//*[@type=\"submit\" and @value=\"Assign\"]");
	
	
	
	public ManageFacultyPage(WebDriver driver) {
		this.driver = driver;
	}

	

	//add faculty method
	public void addFaculty() {
		driver.findElement(mFaculty).click();
		driver.findElement(afaculty).click();
		driver.findElement(fname).sendKeys("Test Faculty");
		driver.findElement(email).sendKeys("test@gmail.com");
		driver.findElement(exp).sendKeys("5");
		driver.findElement(address).sendKeys("Test Address");
		driver.findElement(qulification).sendKeys("M.Tech");
		driver.findElement(mno).sendKeys("9876543210");
		driver.findElement(skill).sendKeys("Java");
		driver.findElement(add).click();
		
	}
	
	//view faculty method
	public void viewFaculty() {
		driver.findElement(mFaculty).click();
		driver.findElement(vfaculty).click();
		driver.findElement(checckbox).click();
		driver.findElement(deactivate).click();
		driver.findElement(checckbox).click();
		driver.findElement(activate).click();
	}
	
	//assign faculty to module method
	public void assignFacultyToModule() {
		driver.findElement(mFaculty).click();
		driver.findElement(asfaculty).click();

		Select select1 = new Select(driver.findElement(faculty));
		select1.selectByVisibleText("Pragati Gawai");

		
		driver.findElement(course).click();
//		driver.findElement(assign).click();
		
	}
}
