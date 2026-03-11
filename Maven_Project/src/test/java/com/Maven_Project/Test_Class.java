package com.Maven_Project;

import org.openqa.selenium.By; // ← Change if your Base_Class package is different

public class Test_Class extends Base_Class {

	public static void main(String[] args) {

		launchBrowser("chrome");

		launchUrl("https://www.facebook.com/");

		takeScreenShots();

		titleOfPage();

		clickOnElement(driver.findElement(By.xpath("//span[text()='Create new account']")));

		navigation("back");
		navigation("forward");
		navigation("refresh");

		takeScreenShots();

		closeOrQuit("quit");

		System.out.println("🎉 Simple Test Completed Successfully using Base_Class methods!");
	}
}