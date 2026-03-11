package com.Maven_Project;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {

 public static WebDriver driver;

 protected static WebDriver launchBrowser(String browserName) {
     try {
         if (browserName.equalsIgnoreCase("chrome")) {
             driver = new ChromeDriver();
         } else if (browserName.equalsIgnoreCase("edge")) {
             driver = new EdgeDriver();
         } else if (browserName.equalsIgnoreCase("firefox")) {
             driver = new FirefoxDriver();
         }
     } catch (Exception e) {
         Assert.fail("Error: Occur During Browser Launch");
     }
     driver.manage().window().maximize();
     return driver;
 }

 protected static void launchUrl(String url) {
	 	try {
         driver.navigate().to(url);
     } catch (Exception e) {
         Assert.fail("Error: Occur During Browser Launch");
     }
 }

 protected static void clickOnElement(WebElement element) {
     try {
         element.click();
     } catch (Exception e) {
         Assert.fail("Error: Occur during clicking a button");
     }
 }

 protected static void titleOfPage() {
     try {
         System.out.println(driver.getTitle());
         System.out.println(driver.getCurrentUrl());
     } catch (Exception e) {
         Assert.fail("Error: Occur during getting page title or getting URL");
     }
 }

 protected static void closeOrQuit(String type) {
     try {
         if (type.equalsIgnoreCase("close")) {
             driver.close();
         } else if (type.equalsIgnoreCase("quit")) {
             driver.quit();
         }
     } catch (Exception e) {
         Assert.fail("Error: Occurs During window close/quit");
     }
 }

 protected static void isDisplayed(WebElement element) {
     try {
         boolean displayed = element.isDisplayed();
         System.out.println(displayed);
     } catch (Exception e) {
         Assert.fail("Error: during isDisplayed check");
     }
 }

 protected static void takeScreenShots() {
     try {
         Date currentDate = new Date();
         String replace = currentDate.toString().replace(" ", "_").replace(":", "_");
         File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
         FileHandler.copy(source, new File("./Screenshots/Facebook_" + replace + ".png"));
     } catch (Exception e) {
         Assert.fail("Error: Occur During Taking Screenshots");
     }
 }

 protected static void getDomText(WebElement element) {
     try {
         System.out.println(element.getText());
     } catch (Exception e) {
         Assert.fail("Error: Occurs During Getting Text");
     }
 }

 protected static void isEnabled(WebElement element) {
     try {
         boolean enabled = element.isEnabled();
         System.out.println(enabled);
     } catch (Exception e) {
         Assert.fail("Error: during isEnabled check");
     }
 }

 protected void allSelectedOption(WebElement element) {
     try {
         Select select = new Select(element);
         List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
         System.out.println(allSelectedOptions);
     } catch (Exception e) {
         Assert.fail("Error: During all selected dropdown options");
     }
 }

 protected static void promptAlert(String value) {
     try {
         Alert alert = driver.switchTo().alert();
         alert.sendKeys(value);
         alert.accept();
     } catch (Exception e) {
         Assert.fail("Error: Occurs during prompt Alert");
     }
 }

 protected static void isSelected(WebElement element) {
     try {
         boolean selected = element.isSelected();
         System.out.println(selected);
     } catch (Exception e) {
         Assert.fail("Error: during isSelected check");
     }
 }

 protected void isMultiple(WebElement element) {
     try {
         Select select = new Select(element);
         boolean multiple = select.isMultiple();
         System.out.println(multiple);
     } catch (Exception e) {
         Assert.fail("Error: During checking the dropdown have multiple selected options");
     }
 }

 protected static void simpleDismissAlert(String type) {
     try {
         Alert alert = driver.switchTo().alert();
         if (type.equalsIgnoreCase("accept")) {
             alert.accept();
         } else if (type.equalsIgnoreCase("dismiss")) {
             alert.dismiss();
         }
     } catch (Exception e) {
         Assert.fail("Error: Occurs During Simple Alert");
     }
 }

 protected void getOptions(WebElement element) {
     try {
         Select select = new Select(element);
         List<WebElement> options = select.getOptions();
         System.out.println(options);
     } catch (Exception e) {
         Assert.fail("Error: During getting dropdown options");
     }
 }

 protected static void actionMethod(WebElement element, String type) {
     try {
         Actions action = new Actions(driver);
         if (type.equalsIgnoreCase("click")) {
             action.click(element).perform();
         } else if (type.equalsIgnoreCase("right click")) {
             action.contextClick(element).perform();
         } else if (type.equalsIgnoreCase("double click")) {
             action.doubleClick(element).perform();
         } else if (type.equalsIgnoreCase("move to element")) {
             action.moveToElement(element);
         }
     } catch (Exception e) {
         Assert.fail("Error: during Action Class");
     }
 }

 protected static void navigation(String navigate) {
     try {
         if (navigate.equalsIgnoreCase("back")) {
             driver.navigate().back();
         } else if (navigate.equalsIgnoreCase("forward")) {
             driver.navigate().forward();
         } else if (navigate.equalsIgnoreCase("refresh")) {
             driver.navigate().refresh();
         }
     } catch (Exception e) {
         Assert.fail("Error: Occurs During Navigation");
     }
 }

 protected void robotMethod(String action) {
     try {
         Robot robot = new Robot();
         if (action.equalsIgnoreCase("enter")) {
             robot.keyPress(KeyEvent.VK_ENTER);
             robot.keyRelease(KeyEvent.VK_ENTER);
         } else if (action.equalsIgnoreCase("tab")) {
             robot.keyPress(KeyEvent.VK_TAB);
             robot.keyRelease(KeyEvent.VK_TAB);
         }
     } catch (Exception e) {
         Assert.fail("Error: During Robot Class");
     }
 }

 protected void getFirstSelectedOption(WebElement element) {
     try {
         Select select = new Select(element);
         WebElement firstSelectedOption = select.getFirstSelectedOption();
         System.out.println(firstSelectedOption);
     } catch (Exception e) {
         Assert.fail("Error: During First selected dropdown option");
     }
 }

 protected void explicitWait(WebElement element, int seconds, String type, By locator) {
     try {
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
         if (type.equalsIgnoreCase("element visible")) {
             wait.until(ExpectedConditions.visibilityOf(element));
         } else if (type.equalsIgnoreCase("clickable")) {
             wait.until(ExpectedConditions.elementToBeClickable(element));
         } else if (type.equalsIgnoreCase("selected")) {
             wait.until(ExpectedConditions.elementToBeSelected(element));
         } else if (type.equalsIgnoreCase("presence")) {
             wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
         } else {
             wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
         }
     } catch (Exception e) {
         Assert.fail("Error: during Wait");
     }
 }

 protected static void javaScriptMethod(WebElement element, String type) {
     try {
         JavascriptExecutor js = (JavascriptExecutor) driver;
         if (type.equalsIgnoreCase("scroll into view")) {
             js.executeScript("arguments[0].scrollIntoView(true);", element);
         } else if (type.equalsIgnoreCase("scroll down")) {
             js.executeScript("window.scrollBy(0,500)");
         } else if (type.equalsIgnoreCase("scroll up")) {
             js.executeScript("window.scrollBy(0,-500)");
         } else if (type.equalsIgnoreCase("sendKeys")) {
             js.executeScript("arguments[0].setAttribute('value','Amitesh');", element);
         } else if (type.equalsIgnoreCase("click")) {
             js.executeScript("arguments[0].click()", element);
         }
     } catch (Exception e) {
         Assert.fail("Error: during JavaScript");
     }
 }
}