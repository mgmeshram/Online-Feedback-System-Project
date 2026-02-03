package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class LoginPage {

    WebDriver driver;

    By username = By.id("name");
    By password = By.id("password");
    By batch = By.id("drpbatches");
    By signIn = By.id("signIn");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass, String batchName) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        new Select(driver.findElement(batch)).selectByVisibleText(batchName);
        driver.findElement(signIn).click();
    }
}
