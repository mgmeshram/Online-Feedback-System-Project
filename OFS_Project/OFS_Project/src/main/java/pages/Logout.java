package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Logout {
	
	WebDriver driver;
	
	By logoutButton = By.xpath("//*[@id=\"logout\"]");
	

	public Logout(WebDriver driver) {
		this.driver = driver;
	}


	public void logout() {
		
		driver.findElement(logoutButton).click();
	
	}

}
