package com.tutorialsninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	public static ExtentReports generateExtentReport() {
		ExtentReports extentReport = new ExtentReports();
		File extentReportFile = new File(System.getProperty("user.dir")+"\\test-output\\ExtentReports\\extentreport.html");
		ExtentSparkReporter sparkreporter = new ExtentSparkReporter(extentReportFile);
		sparkreporter.config().setTheme(Theme.DARK);
		sparkreporter.config().setReportName("Tutorial ninja test automation result report ");
		sparkreporter.config().setDocumentTitle("TN automation report");
		sparkreporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
		extentReport.attachReporter(sparkreporter);
		Properties configprop = new Properties();
		File configpropfile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialninja\\qa\\config\\config.properties");
		try {
		    FileInputStream fisconfigprop = new FileInputStream(configpropfile);
	        configprop.load(fisconfigprop);
		}catch(Throwable e) {
			e.printStackTrace();
		}
		extentReport.setSystemInfo("APPLICATION URL",configprop.getProperty("url"));
		extentReport.setSystemInfo("BROWSER NAME",configprop.getProperty("browser"));
		extentReport.setSystemInfo("EMAIL",configprop.getProperty("emailaddress"));
		extentReport.setSystemInfo("PASSWORD",configprop.getProperty("password"));
		extentReport.setSystemInfo("USERNAME",System.getProperty("user.name"));
		extentReport.setSystemInfo("OS-NAME",System.getProperty("os.name"));
		extentReport.setSystemInfo("JAVA-VERSION",System.getProperty("java.version"));
		return extentReport;
}
}
