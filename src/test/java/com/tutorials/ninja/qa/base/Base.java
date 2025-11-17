package com.tutorials.ninja.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Driver;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.tutorialsninja.qa.utils.Utilies;

public class Base {
	WebDriver driver;
	public Properties prop;
	public Properties dataprop;
	public Base() {
		prop = new Properties();
		File propfile =new File(System.getProperty("user.dir")+"\\src\\main\\\\java\\com\\tutorialninja\\qa\\config\\config.properties");
		dataprop = new Properties();
		File datapropfile = new File(System.getProperty("user.dir")+"\\src\\main\\\\java\\com\\tutorialninja\\qa\\testdata\\testdata.properties");
		try {
			FileInputStream fis2 = new FileInputStream(datapropfile);
			dataprop.load(fis2);
		}
		catch(Throwable e)
		{
			e.printStackTrace();
		}
		
		try {
			FileInputStream fis = new FileInputStream(propfile);
			prop.load(fis);
		}
		catch(Throwable e)
		{
			e.printStackTrace();
		}
		 
	}
	public WebDriver initializebrowserandopenapplicationURL(String browsername) {
		 
		if(browsername.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(browsername.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilies.implicit_time));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilies.page_load_time));
		driver.get(prop.getProperty("url"));
		return driver;
		
	}

}
