
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.selenium.pages.LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Logintest {

    ExtentReports extent;
    ExtentTest test;
    WebDriver driver;

    // Create the HTML report once before the test suite
    @BeforeSuite
    public void startReport() {
        extent = ExtentManager.createReport();
    }

    // VALID LOGIN TEST
    @Test(priority = 1)
    public void logintestvalid() throws InterruptedException {

        test = extent.createTest("Valid Login Test");

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        LoginPage login = new LoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();

        // Verify successful login
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Valid login failed"
        );

        test.log(Status.INFO, "Entered valid username and password");
        test.log(Status.PASS, "Valid login verified successfully");

        System.out.println("Login successful: " + driver.getCurrentUrl());

        Thread.sleep(4000);
    }

    // INVALID LOGIN TEST
    @Test(priority = 2)
    public void logintestinvalid() {

        test = extent.createTest("Invalid Login Test");

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        LoginPage login = new LoginPage(driver);

        login.enterUsername("prakash");
        login.enterPassword("jami");
        login.clickLoginButton();

        // Verify error message is displayed
        Assert.assertTrue(
                login.errorMessage(),
                "Invalid login error message was not displayed"
        );

        test.log(Status.INFO, "Entered invalid username and password");
        test.log(Status.PASS, "Invalid login error message verified");

        System.out.println("Invalid login verified");
    }

    // Automatically record PASS, FAIL or SKIP
    @AfterMethod
    public void recordTestResult(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, result.getThrowable());
        }
        else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test skipped");
        }

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    // Save the report after all tests finish
    @AfterSuite
    public void endReport() {
        extent.flush();
    }
}
