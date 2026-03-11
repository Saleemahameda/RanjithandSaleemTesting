package com.selenium_concepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserLaunch {

    public static void main(String[] args) {

        // Parent Child --> Upcasting
        // Interface Class
        WebDriver driver = new ChromeDriver();

        // get --> Launch the particular url
        driver.get("https://www.facebook.com/");
        
     // maximize the window
        driver.manage().window().maximize();

        // getTitle --> to get the current title of the site
        String title1 = driver.getTitle();
        System.out.println("Title1: " + title1);

        // getCurrentUrl --> to get the current url of the site
        String currentUrl1 = driver.getCurrentUrl();
        System.out.println("Current Url: " + currentUrl1);
       

        // to --> it will navigate to the next url.
        driver.navigate().to("https://www.instagram.com/");

        // back --> it back from the current page.
        driver.navigate().back();

        // forward --> it forward to the next page.
        driver.navigate().forward();

        String title2 = driver.getTitle();
        System.out.println("Title2: " + title2);

        // refresh --> it refresh the site.
        driver.navigate().refresh();

        // quit: it will terminate the entire browser session
        driver.quit();

    }
}