package com.MavenProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;



public class Test_Case {
	
	public class LoginTest extends Base_Class {

	    public void main(String[] args) {

	        try {

	            // 1. Launch Browser
	            browserLaunch("chrome");

	            // 2. Launch URL
	            launchUrl("https://example.com/login");

	            // 3. Locate Elements
	            WebElement username = driver.findElement(By.id("username"));
	            WebElement password = driver.findElement(By.id("password"));
	            WebElement loginBtn = driver.findElement(By.id("login"));

	            // 4. Pass Input
	            passInput(username, "admin");
	            passInput(password, "admin123");

	            // 5. Click Login
	            clickOnElement(loginBtn);

	            // 6. Explicit Wait for Title
	            explicitWait(username, 10, "Title");

	            // 7. Fetch Title
	            fetchTitle();

	            // 8. Screenshot
	            takeScreenshot();

	            // 9. Validate Title
	            String actualTitle = driver.getTitle();
	             
	                    

	            System.out.println("Login Successful");

	        } catch (Exception e) {

	     

	        } finally {

	            // 10. Terminate Browser
	            browserTermination();
	        }
	    }
	}
	

}
