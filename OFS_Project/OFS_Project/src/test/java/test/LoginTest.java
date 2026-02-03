package test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.CSVUtils;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return CSVUtils.getCSVData(
                "C:\\Users\\USER\\OFS_Project\\OFS_Project\\src\\main\\resources\\testdata\\loginData.csv");
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username, String password, String batch) {
        LoginPage login = new LoginPage(driver);
        login.login(username, password, batch);
        System.out.println("Running Login Test with Username: " + username + ", Password: " + password + ", Batch: " + batch);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("logmein"),
                "Login failed for Course Coordinator"
        );
        
    }
}
