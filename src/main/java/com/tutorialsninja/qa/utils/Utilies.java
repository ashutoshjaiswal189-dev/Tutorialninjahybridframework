package com.tutorialsninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utilies {
	
	public static final int implicit_time =10;
	public static final int page_load_time=5;
	
	public static String generateEmailtimestamp() {
		Date date = new Date();
		String Timestamp= date.toString().replace(" ","_").replace(":","_");
		return "ashutoshjaiswal"+Timestamp+"@gmail.com";
	}
	
	public static Object[][] getTestdatafromexcel(String sheetname) {
		File excelfile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialninja\\qa\\testdata\\TutorialNinjawebapplication.xlsx");
		XSSFWorkbook workbook = null;
		try {
			FileInputStream fisexcel = new FileInputStream(excelfile);
			workbook = new XSSFWorkbook(fisexcel);
		}catch(Throwable e) {
			e.printStackTrace();
		}
		
		
		XSSFSheet sheet = workbook.getSheet(sheetname);
		int rows=sheet.getLastRowNum();
		int cols=sheet.getRow(0).getLastCellNum();
		Object[][] data = new Object[rows][cols];
		for(int i=0;i<rows;i++)
		{
			XSSFRow row = sheet.getRow(i+1);
			for(int j=0;j<cols;j++)
			{
				XSSFCell cell = row.getCell(j);
				CellType cellType = cell.getCellType();
				switch(cellType) {
				case STRING:
					data[i][j]=cell.getStringCellValue();
					break;
				case NUMERIC:
					data[i][j]=Integer.toString((int)cell.getNumericCellValue());
					break;
				case BOOLEAN:
					data[i][j]=cell.getBooleanCellValue();
					break;	
					
				}
			}
		}
		return data;
	}
	public static String capturescreenshot(WebDriver driver, String testname) {
		File srcScreenshotfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destinationScreenshotpath = System.getProperty("user.dir")+"\\screenshot\\"+testname+"+.png";
		try {
			FileHandler.copy(srcScreenshotfile,new File(destinationScreenshotpath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return destinationScreenshotpath;
	}


}
