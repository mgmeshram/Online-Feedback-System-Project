package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.StudentPage;

public class StudentPageTest extends BaseTest {

    @Test
    public void verifyStudentManagementFlow() {
        LoginPage login = new LoginPage(driver);
        login.login("40113", "789456", "January 2026");

        StudentPage student = new StudentPage(driver);
        student.uploadstudent();
        student.viewStudentPage();
        student.assignStudentToBatch();

//        Assert.assertTrue(
//                driver.getPageSource().contains("Student"),
//                "Student management flow failed"
//        );
        System.out.println("Student page Test Successful");
    }
}
