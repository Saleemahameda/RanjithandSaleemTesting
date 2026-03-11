package com.seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_testing {
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//driver.get("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		
		driver.get("https://vinothqaacademy.com/drop-down/");
		
		Thread.sleep(3000);
		
		WebElement Clickable = driver.findElement(By.xpath("//span[@class='mbsc-textfield-tags-placeholder mbsc-ios']"));
		
		Clickable.click();
		
		//Multi-select
		WebElement Multiple = driver.findElement(By.id("demo-multiple-select"));
		
		
		
		//Syntax of Dropdown
		Select  te = new Select(Multiple);
		boolean Checking = te.isMultiple();
		
		if(Checking) {
			
			te.selectByIndex(1);
			te.selectByValue("3");
			
		}
		
		
	}	

}
