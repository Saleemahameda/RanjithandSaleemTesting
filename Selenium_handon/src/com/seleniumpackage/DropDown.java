package com.seleniumpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://letcode.in/dropdowns");
        driver.manage().window().maximize();

        // Multiple Dropdown
        WebElement superHeros = driver.findElement(By.id("superheros"));
        Select s1 = new Select(superHeros);
        boolean multiple = s1.isMultiple();

        if (multiple) {

            // Select options
            s1.selectByVisibleText("Batman");
            s1.selectByVisibleText("Iron Man");

            // First selected option
            WebElement first = s1.getFirstSelectedOption();
            System.out.println("First Selected: " + first.getText());

            // All selected options
            List<WebElement> selected = s1.getAllSelectedOptions();

            System.out.println("\nAll Selected Options:");
            for (WebElement ele : selected) {
            	String text = ele.getText();
            	System.out.println(text);
            }

            // Deselect all
            s1.deselectAll();
        }

        // Get all dropdown options
        List<WebElement> options = s1.getOptions();

        System.out.println("\nAll Dropdown Values:");
        for (WebElement listOf : options) {
        	String text1 = listOf.getText();
            System.out.println(text1);
        }

        driver.quit();
    }
}
