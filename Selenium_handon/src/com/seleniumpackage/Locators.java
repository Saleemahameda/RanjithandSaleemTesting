package com.seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	
	public static void main(String[] args) {
		
		WebDriver  driver = new ChromeDriver();
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		driver.manage().window().maximize();
		
		String title = driver.getTitle();
		System.out.println("Title of the WebSite :" +title);
		
		
		WebElement Username = driver.findElement(By.id("username"));
		Username.sendKeys("student");
		
		WebElement Password = driver.findElement(By.id("password"));
		Password.sendKeys("Password123");
		
		String currentUrl = driver.getCurrentUrl();
	    System.out.println("Current URL :"+ currentUrl);
	    
	    WebElement Sumbit = driver.findElement(By.id("submit"));
	    Sumbit.click();
	    
	    
		String currentUrl1 = driver.getCurrentUrl();
	    System.out.println("After Login Page URL :"+ currentUrl1);
	    
	    WebElement Link = driver.findElement(By.partialLinkText("out"));
	    Link.click();
	    
	    String Backtomainpage = driver.getCurrentUrl();
	    System.out.println("Back to main page :"+ Backtomainpage);
		
		driver.quit();
		
		
		
		
	}
	
}
