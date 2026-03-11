package com.selenium_concepts;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteTest {

    public static void main(String [] ravi) throws InterruptedException {
  
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");

        driver.manage().window().maximize();

        Thread.sleep(2000);

        WebElement name = driver.findElement(By.xpath(
            "/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[1]/div[1]/div/div/div/div[2]/div[1]/input[1]"
        ));

        name.sendKeys("Ajay");
    }
}