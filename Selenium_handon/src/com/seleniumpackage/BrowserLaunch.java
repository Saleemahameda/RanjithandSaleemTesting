package com.seleniumpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserLaunch {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.indiapost.gov.in/");
		
		driver.manage().window().maximize();

		String Gettitle = driver.getTitle();
		System.out.println("get title of the page : " + Gettitle);

		driver.navigate().to("https://www.flipkart.com");

		driver.navigate().back();

		driver.navigate().forward();

		String Gettitle1 = driver.getTitle();
		System.out.println("title of the page : " + Gettitle1);

		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current URL Page :" + currentUrl);

		driver.navigate().refresh();

		driver.quit();

	}

}
