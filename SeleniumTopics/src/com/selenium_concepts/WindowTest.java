package com.selenium_concepts;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");

        driver.manage().window().maximize();

        String title1 = driver.getTitle();
        System.out.println("Parent window title: " + title1);

        String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window: " + parentWindow);

        Thread.sleep(3000);

        WebElement newTab = driver.findElement(By.id("newTabBtn"));
        newTab.click();

        // --> Open the new tab here
        // --> Totally 2 tabs here

        Set<String> windowHandles = driver.getWindowHandles();
        System.out.println(windowHandles);

        List<String> windows = new ArrayList<String>(windowHandles);
        String childWindow = windows.get(1);

        String title2 = driver.switchTo().window(childWindow).getTitle();
        System.out.println("Child window title: " + title2);

        Thread.sleep(3000);

        WebElement simpleAlert = driver.findElement(By.id("alertBox"));
        simpleAlert.click();
    }
}