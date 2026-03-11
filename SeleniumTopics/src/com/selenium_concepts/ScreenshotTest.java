package com.selenium_concepts;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");

        Thread.sleep(3000);

        // TakesScreenshot --> Interface
        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        File destination = new File(
                "C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\Selenium Java\\SeleniumJava_class\\SeleniumTopics\\ScreenShots\\AmazonHomepage.png");

        FileHandler.copy(source, destination);
    }
}
