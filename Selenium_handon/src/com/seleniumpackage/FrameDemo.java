package com.seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://demo.automationtesting.in/Frames.html");

		driver.manage().window().maximize();

		Thread.sleep(2000);

		// Outer frame
		driver.switchTo().frame("singleframe");

		WebElement fName = driver.findElement(By.xpath("//div/input[@type='text'][1]"));
		fName.sendKeys("Arun");

		driver.switchTo().defaultContent();

		// Mulit frame

		WebElement Iframe = driver.findElement(By.linkText("Iframe with in an Iframe"));
		Iframe.click();

		Thread.sleep(1000);

		WebElement Multi = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(Multi);

		WebElement Nested = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
		driver.switchTo().frame(Nested);

		WebElement fName1 = driver.findElement(By.xpath("//div/input[@type='text']"));
		fName1.sendKeys("Arun");

		driver.switchTo().defaultContent();
		
		driver.quit();
	}
}
