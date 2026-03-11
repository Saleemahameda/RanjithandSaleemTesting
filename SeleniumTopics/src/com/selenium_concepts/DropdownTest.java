package com.selenium_concepts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://letcode.in/dropdowns");

        driver.manage().window().maximize();

        // Select --> Single Dropdown
        WebElement fruits = driver.findElement(By.id("fruits"));
        Select s = new Select(fruits);
        s.selectByValue("2");

        // --> Multiple Dropdown
        WebElement superHeros = driver.findElement(By.id("superheros"));
        Select s1 = new Select(superHeros);
        boolean multiple = s1.isMultiple();

        if (multiple) {

            s1.selectByIndex(0);
            s1.selectByValue("ta");
            s1.selectByVisibleText("Batman");
        }

        s1.deselectByValue("bt");
        s1.selectByVisibleText("Black Panther");

        // Get all options in dropdown
        List<WebElement> options = s1.getOptions();

        for (int i = 0; i < options.size(); i++) {

            WebElement allOptions = options.get(i);
            String text = allOptions.getText();
            System.out.println(text);
        }

        Thread.sleep(5000);

        driver.quit();
    }
}
