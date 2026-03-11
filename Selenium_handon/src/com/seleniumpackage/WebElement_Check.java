package com.seleniumpackage;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElement_Check {
	
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Thread.sleep(2000);
	
		WebElement SearchId = driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		
		boolean displayed = SearchId.isDisplayed();
		
		if(displayed) {
			SearchId.sendKeys("Amrica");
		
		}else {
			throw new Exception ("Element is not displayed!!!");
			
		}
		SearchId.clear();
		SearchId.sendKeys("India");
		
		WebElement Searchbutton = driver.findElement(By.xpath("//span/input[@class='wikipedia-search-button']"));
		
		String attribute = Searchbutton.getAttribute("Xpath");
		System.out.println("ID Attribute"+ attribute);
		
		//boolean selected = Searchbutton.isSelected();
		//System.out.println("Search button is selected  "+ selected);
		
		boolean enabled = Searchbutton.isEnabled();
		
		if(enabled) {
			
			Searchbutton.click();
		
		}else {
			throw new Exception ("Element is not displayed!!!");
			
		}
		
	   //ScreenShot
		
		TakesScreenshot ts =(TakesScreenshot) driver;	
		
		File source = ts.getScreenshotAs(OutputType.FILE);
		
		File destination = new File("C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\"
				+ "Selenium Java\\SeleniumJava_class\\Selenium_handon\\ScreenShots\\Search.png");
	  
		FileHandler.copy(source, destination);
		
		Thread.sleep(2000);
		
		driver.close();
		

		
	}

}
