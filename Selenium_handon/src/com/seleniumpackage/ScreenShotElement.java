package com.seleniumpackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotElement {

	public static void main(String[] args) throws IOException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("http://www.facebook.com");

		WebElement Word = driver.findElement(By.xpath("//div/span[contains(text(),'Explore the things')]"));

		// Screenshot

		File source = Word.getScreenshotAs(OutputType.FILE);

		File destination = new File("C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\"
				+ "Selenium Java\\SeleniumJava_class\\Selenium_handon\\ScreenShots\\Element.png");

		FileHandler.copy(source, destination);

		System.out.println("Word element screenshot captured successfully");

		driver.quit();

	}

}
