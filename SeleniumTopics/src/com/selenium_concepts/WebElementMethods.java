package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        
        Thread.sleep(2000);

        WebElement searchBar = driver.findElement(By.id("twotabsearchtextbox"));

        boolean displayed = searchBar.isDisplayed();
        

        if (displayed) {
            searchBar.sendKeys("Samsung Mobiles");
        } else {
            throw new Exception("Element is not displayed!!!");
        }

        searchBar.clear();
        searchBar.sendKeys("Oneplus Mobiles");

        
        WebElement searchBtn = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));

        String attribute = searchBtn.getAttribute("id");
        System.out.println("Attribute value of id: " + attribute);

        boolean selected = searchBtn.isSelected();
        System.out.println("IsSelected : " + selected);

        boolean enabled = searchBtn.isEnabled();

        if (enabled) {
            searchBtn.click();
        } else {
        	
         throw new Exception("Element is not enabled!!!");
        }

        WebElement oneplusElement = driver.findElement(
                By.xpath("(//span[contains(text(),'Oneplus Mobiles')])[1]"));

        String text = oneplusElement.getText();
        System.out.println(text);
    }
    

    
       
          
    
}
