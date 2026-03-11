package com.selenium_concepts;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://letcode.in/frame");

        driver.manage().window().maximize();

        Thread.sleep(2000);

        // Outer frame
        driver.switchTo().frame("firstFr");

        WebElement fName = driver.findElement(
                By.xpath("//input[@placeholder='Enter name']"));
        fName.sendKeys("Arun");

        Thread.sleep(2000);

        WebElement lName = driver.findElement(
                By.xpath("//input[@name='lname']"));
        lName.sendKeys("Kumar");

        Thread.sleep(2000);

        // Inner frame
        WebElement innerframe = driver.findElement(
                By.xpath("//iframe[@src='innerFrame']"));
        driver.switchTo().frame(innerframe);

        WebElement email = driver.findElement(
                By.xpath("//input[@name='email']"));
        email.sendKeys("arun01@gmail.com");

        driver.switchTo().defaultContent();

        // Main page
        WebElement courses = driver.findElement(By.linkText("Courses"));
        courses.click();
    }
}