package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.facebook.com/");

        driver.manage().window().maximize();

        // email, password, login
        // 1. To find out the element
        WebElement email = driver.findElement(By.id("email"));
        // 2. To perform some action
        email.sendKeys("shajahan07@gmail.com");

        WebElement password = driver.findElement(By.name("pass"));
        password.sendKeys("12345678");

        WebElement login = driver.findElement(By.name("login"));
        login.click();

        WebElement element = driver.findElement(By.linkText("Forgotten password?"));

    }
}