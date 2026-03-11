package com.seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_demo {
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://login.salesforce.com/?locale=in");
		
		
		
		WebElement Mail = driver.findElement(By.xpath("//input[@id='username']"));
		Mail.sendKeys("ranjit79994@agentforce.com");
		
		WebElement Password = driver.findElement(By.xpath("//input[@type='password']"));
		Password.sendKeys("Windatacloud@123");
		
		WebElement Login = driver.findElement(By.xpath("//input[@id='Login']"));
		Login.click();
		
		
		
		
	}

}
