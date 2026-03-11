package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Demo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        // Relative Xpath
        // Basic Xpath
        WebElement email = driver.findElement(
                By.xpath("//input[@placeholder='Email address or phone number']"));
        email.sendKeys("Shajahan77@gmail.com");

        WebElement pwd = driver.findElement(
                By.xpath("//input[@type='password']"));
        pwd.sendKeys("12345678");

        // Xpath with text
        WebElement login = driver.findElement(
                By.xpath("//button[text()='Log in']"));
        login.click();

        driver.navigate().to("https://www.amazon.in/");

        Thread.sleep(2000);

        // Xpath with index
        WebElement electronics = driver.findElement(
                By.xpath("(//div[@class='nav-div'])[14]"));
        electronics.click();
        
        driver.quit();
    }
}
