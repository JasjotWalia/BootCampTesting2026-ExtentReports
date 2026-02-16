package Extent_Reports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import library.Reusability;

public class VerifyPageTitle {
	WebDriver driver;
	ExtentReports report;
	ExtentTest logger;

	@Test
	public void VerifyTitle() {
		report = new ExtentReports("C:\\coforge\\Testing Materials\\Extent Reports\\ExtentReport.html");
		logger = report.startTest("Verify Page Title using Assert");
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		logger.log(LogStatus.INFO, "Browser Launched Successfully");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		logger.log(LogStatus.INFO, "Entered username in edit box");
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		logger.log(LogStatus.INFO, "Entered password in edit box");
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		logger.log(LogStatus.INFO, "Submit Button clicked");
		
		Assert.assertTrue(driver.getTitle().contains("Swag Labs"),
				"User not able to login successfully - Invalid Credentials");
		System.out.println("User logged in successfully - Valid Credentials");
		logger.log(LogStatus.PASS, "User successfully Logged in");
		
	}
	@AfterMethod
	public void down(ITestResult res) {
		if(res.getStatus()==ITestResult.FAILURE) {
			String ss=Reusability.getCurrentDateTime();
			logger.log(LogStatus.FAIL, ss);
		}
		report.endTest(logger);
		report.flush();
		driver.get("C:\\coforge\\Testing Materials\\Extent Reports\\ExtentReport.html");
	}

}
