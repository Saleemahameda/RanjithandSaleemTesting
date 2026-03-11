package com.iptclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeOptionsExample {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--headless");
        
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com/");

        System.out.println("Chrome launched with options");

        driver.quit();
    }
}