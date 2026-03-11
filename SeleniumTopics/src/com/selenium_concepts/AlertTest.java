package com.selenium_concepts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://letcode.in/alert");

        driver.manage().window().maximize();

        WebElement simple = driver.findElement(By.id("accept"));
        simple.click();

        // Pop-up is displayed
        Alert alert = driver.switchTo().alert();
        String text = alert.getText();
        System.out.println(text);

        alert.accept();

        WebElement courses = driver.findElement(By.linkText("Courses"));
        courses.click();
    }
}