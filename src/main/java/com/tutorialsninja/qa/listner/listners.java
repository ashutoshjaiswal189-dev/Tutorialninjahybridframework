package com.tutorialsninja.qa.listner;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tutorialsninja.qa.utils.ExtentReporter;
import com.tutorialsninja.qa.utils.Utilies;

public class listners implements ITestListener{
	ExtentReports extentreport;
	ExtentTest extenttest;
	WebDriver driver;
	String testname;
	
	@Override
	public void onStart(ITestContext context) {
		extentreport = ExtentReporter.generateExtentReport();
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		testname = result.getName();
		extenttest = extentreport.createTest(testname);
		extenttest.log(Status.INFO,testname+"started executing");
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		extenttest = extentreport.createTest(testname);
		extenttest.log(Status.INFO,testname+" passed");
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		System.out.println("screenshot taken");
		extenttest = extentreport.createTest(testname);
		WebDriver driver = null;
		try {
			driver = (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String destinationScreenshotpath= Utilies.capturescreenshot(driver, testname);
	    extenttest.addScreenCaptureFromPath(destinationScreenshotpath);
	    extenttest.log(Status.INFO, result.getThrowable());
	    extenttest.log(Status.INFO, testname+"got failed");
		

		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		extenttest.log(Status.INFO, result.getThrowable());
		extenttest.log(Status.SKIP, testname+"got skipped");
		
	


	}


	@Override
	public void onFinish(ITestContext context) {
		extentreport.flush();
		String PathofExtentReport =System.getProperty("user.dir")+"\\test-output\\ExtentReports\\junitreports\\extentreport.html";
		File extentreport = new File(PathofExtentReport);
		try {
			Desktop.getDesktop().browse(extentreport.toURI());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

}
