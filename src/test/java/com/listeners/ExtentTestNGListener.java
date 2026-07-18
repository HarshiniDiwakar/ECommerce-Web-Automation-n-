package com.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
import com.base.BaseTest;
import com.listeners.extentManager;
import com.utililities.ScreenShotUtils;

	public class ExtentTestNGListener implements ITestListener {
		

	    private static ExtentReports extent = extentManager.getInstance();

	    private static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();

	    public void onStart(ITestContext context) {

	        System.out.println("Execution Started");
	    }

	    public void onTestStart(ITestResult result) {

	        ExtentTest extentTest =extent.createTest(result.getMethod().getMethodName());

	        test.set(extentTest);
	    }

	    public void onTestSuccess(ITestResult result) {

	        test.get().log(Status.PASS, "Test Passed");
	    }

	    public void onTestSkipped(ITestResult result) {

	        test.get().log(Status.SKIP, "Test Skipped");
	    }

	    public void onFinish(ITestContext context) {

	        extent.flush();

	        System.out.println("Report Generated Successfully");
	    }
	    
	    @Override
	    public void onTestFailure(ITestResult result) {
	    	
	    	 WebDriver driver = ((BaseTest) result.getInstance()).getDriver();

	        String path = ScreenShotUtils.captureScreenshot(driver, result.getName());

	        System.out.println(path);
	        
	        test.get().log(Status.FAIL, "Test Failed");

	        test.get().fail(result.getThrowable());
	    }

	}

