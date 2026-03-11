package com.seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://letcode.in/alert");

		System.out.println("\n******Simple**************");

		WebElement Simple = driver.findElement(By.id("accept"));
		Simple.click();

		org.openqa.selenium.Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);

		alert.accept();

		System.out.println("\n******Confirm**************");

		Thread.sleep(2000);

		WebElement Confirm = driver.findElement(By.xpath("//button[contains(text(),'Confirm Alert')]"));
		Confirm.click();

		org.openqa.selenium.Alert alert1 = driver.switchTo().alert();
		String text1 = alert1.getText();
		System.out.println(text1);

		alert1.accept();

		Thread.sleep(2000);

		System.out.println("\n******Prompt**************");

		WebElement Prompt = driver.findElement(By.xpath("//button[contains(text(),'Prompt Alert')]"));
		Prompt.click();

		org.openqa.selenium.Alert alert2 = driver.switchTo().alert();
		alert2.sendKeys("Ranjith.R");

		alert2.accept();

		WebElement Entertext = driver.findElement(By.xpath("//p[@id='myName']"));
		String text2 = Entertext.getText();
		System.out.println(text2);

		Thread.sleep(2000);

		driver.quit();

	}

}
