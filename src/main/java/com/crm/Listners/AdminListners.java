package com.crm.Listners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class AdminListners implements ITestListener{
	  public static ExtentSparkReporter spark;
	    public static ExtentReports report;
	    public static ExtentTest test;
	    @Override
	    public void onStart(ITestContext context) {

	        spark = new ExtentSparkReporter(
	                "./src/test/resources/reports/AdminModule.html");

	        spark.config().setDocumentTitle("OrangeHRM Automation");
	        spark.config().setReportName("Admin Module Report");
	        spark.config().setTheme(Theme.STANDARD);

	        report = new ExtentReports();
	        report.attachReporter(spark);

	        report.setSystemInfo("OS", "Windows 11");
	        report.setSystemInfo("Browser", "Chrome");
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        String name = result.getMethod().getMethodName();
	        Reporter.log(name + " is onTestStart", true);
	        test = report.createTest(name);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        test.log(Status.PASS,
	                result.getMethod().getMethodName() + " is PASSED");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {

	        String name = result.getMethod().getMethodName();
	        Reporter.log(name + " is onTestFailure", true);

	        Object testClass = result.getInstance();

	        try {
	            WebDriver driver =
	                (WebDriver) testClass.getClass()
	                .getSuperclass()
	                .getDeclaredField("driver")
	                .get(testClass);

	            TakesScreenshot ts = (TakesScreenshot) driver;
	            String base64 = ts.getScreenshotAs(OutputType.BASE64);

	            test.addScreenCaptureFromBase64String(base64);
	            test.log(Status.FAIL, name + " FAILED");

	        } catch (Exception e) {
	            test.log(Status.FAIL,
	                    "Screenshot capture failed: " + e.getMessage());
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        test.log(Status.SKIP,
	                result.getMethod().getMethodName() + " is SKIPPED");
	    }
	    
	    @Override
	    public void onFinish(ITestContext context) {
	        Reporter.log("onFinish", true);
	        report.flush();
	    }
}
