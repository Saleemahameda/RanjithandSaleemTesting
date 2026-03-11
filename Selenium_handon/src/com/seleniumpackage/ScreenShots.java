package com.seleniumpackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShots {
	
	
	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://www.facebook.com");
		
		//Screenshot
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File Getfor = ts.getScreenshotAs(OutputType.FILE);
		
		File storeing = new File(
		"C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\Selenium Java\\SeleniumJava_class\\Selenium_handon\\ScreenShots\\screenshots.png");
		
		FileHandler.copy(Getfor, storeing);
		
		
		
	}

}
