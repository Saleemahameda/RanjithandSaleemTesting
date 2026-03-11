package com.MavenProject;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.Alert;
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
import org.openqa.selenium.support.ui.WebDriverWait;



public class Base_Class {
	public static WebDriver driver;

	protected static WebDriver browserLaunch(String browserName) {
	    try {
	        if (browserName.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } else if (browserName.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        } else if (browserName.equalsIgnoreCase("Edge")) {
	            driver = new EdgeDriver();
	        }
	    } catch (Exception e) {
	      
	    }
	    driver.manage().window().maximize();
	    return driver;
	}

	protected static void launchUrl(String Url) {
	    try {
	        driver.get(Url);
	    } catch (Exception e) {
	      
	    }
	}

	protected static void passInput(WebElement element, String value) {
	    try {
	        element.sendKeys(value);
	    } catch (Exception e) {
	      
	    }
	}

	protected void mouseAction(WebElement element, String action) {
	    Actions act = new Actions(driver);
	    try {
	        if (action.equalsIgnoreCase("click")) {
	            act.click(element).perform();
	        } else if (action.equalsIgnoreCase("Doubleclick")) {
	            act.doubleClick(element).perform();
	        } else if (action.equalsIgnoreCase("RightClick")) {
	            act.contextClick(element).perform();
	        } else if (action.equalsIgnoreCase("MoveTo")) {
	            act.moveToElement(element).perform();
	        }
	    } catch (Exception e) {
	    	
	    }
	}

	protected static void takeScreenshot() {
	    try {
	        Date currentDate = new Date();
	        String replace = currentDate.toString().replace(" ", "_").replace(":", "_");
	        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileHandler.copy(source, new File("./Screenshot//" + replace + ".png"));
	    } catch (Exception e) {
	       
	    }
	}

	public static void implicitWait(String time, int value) {
	    try {
	        if (time.equalsIgnoreCase("Seconds")) {
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(value));
	        } else if (time.equalsIgnoreCase("Minutes")) {
	            driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(value));
	        }
	    } catch (Exception e) {
	        
	    }
	}

	protected static void robotAction(String action) {
	    try {
	        Robot robot = new Robot();
	        if (action.equalsIgnoreCase("enter")) {
	            robot.keyPress(KeyEvent.VK_ENTER);
	            robot.keyRelease(KeyEvent.VK_ENTER);
	        } else if (action.equalsIgnoreCase("Down")) {
	            robot.keyPress(KeyEvent.VK_DOWN);
	            robot.keyRelease(KeyEvent.VK_DOWN);
	        } else if (action.equalsIgnoreCase("Up")) {
	            robot.keyPress(KeyEvent.VK_UP);
	            robot.keyRelease(KeyEvent.VK_UP);
	        } else if (action.equalsIgnoreCase("Tab")) {
	            robot.keyPress(KeyEvent.VK_TAB);
	            robot.keyRelease(KeyEvent.VK_TAB);
	        }
	    } catch (Exception e) {
	       
	    }
	}

	protected static void radioButton(WebElement element) {
	    try {
	        if (!element.isSelected()) {
	            element.click();
	        }
	    } catch (Exception e) {
	        
	    }
	}

	protected static void explicitWait(WebElement element, int seconds, String type) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        if (type.equalsIgnoreCase("Visible")) {
	            wait.until(ExpectedConditions.visibilityOf(element));
	        } else if (type.equalsIgnoreCase("Selected")) {
	            wait.until(ExpectedConditions.elementToBeSelected(element));
	        } else if (type.equalsIgnoreCase("Clickable")) {
	            wait.until(ExpectedConditions.elementToBeClickable(element));
	        } else if (type.equalsIgnoreCase("Title")) {
	            wait.until(ExpectedConditions.titleContains(type));
	        }
	    } catch (Exception e) {
	        
	    }
	}

	protected static void promptAlert(String prompt, String Decide) {
	    try {
	        Alert alert = driver.switchTo().alert();
	        alert.sendKeys(prompt);
	        if (Decide.equalsIgnoreCase("Accept")) {
	            alert.accept();
	        } else if (Decide.equalsIgnoreCase("Dismiss")) {
	            alert.dismiss();
	        }
	    } catch (Exception e) {
	  
	    }
	}

	protected static void currentUrl() {
	    try {
	        String url = driver.getCurrentUrl();
	        System.out.println("Current URL is : " + url);
	    } catch (Exception e) {
	       
	    }
	}

	protected static void fetchTitle() {
	    try {
	        String title = driver.getTitle();
	        System.out.println("Current Title is : " + title);
	    } catch (Exception e) {
	        
	    }
	}

	protected static void elementStatus(WebElement element, String status) {
	    try {
	        if (status.equalsIgnoreCase("isEnabled")) {
	            boolean enabled = element.isEnabled();
	            System.out.println("Is Element Enabled : " + enabled);
	        } else if (status.equalsIgnoreCase("isDisplayed")) {
	            boolean displayed = element.isDisplayed();
	            System.out.println("Is Element Displayed : " + displayed);
	        } else if (status.equalsIgnoreCase("isSelected")) {
	            boolean selected = element.isSelected();
	            System.out.println("Is Element Selected : " + selected);
	        }
	    } catch (Exception e) {
	        
	    }
	}

	protected static void clickOnElement(WebElement element) {
	    try {
	        element.click();
	    } catch (Exception e) {
	        
	    }
	}

	protected static void closeWindow() {
	    try {
	        driver.close();
	    } catch (Exception e) {
	        
	    }
	}

	protected static void navigateToFro(String ToFro) {
	    try {
	        if (ToFro.equalsIgnoreCase("forward")) {
	            driver.navigate().forward();
	        } else if (ToFro.equalsIgnoreCase("back")) {
	            driver.navigate().back();
	        } else if (ToFro.equalsIgnoreCase("Refresh")) {
	            driver.navigate().back();
	        }
	    } catch (Exception e) {
	       
	    }
	}

	protected static void alertAcceptDismiss(String value) {
	    try {
	        Alert alert = driver.switchTo().alert();
	        if (value.equalsIgnoreCase("Accept")) {
	            alert.accept();
	        } else if (value.equalsIgnoreCase("Dismiss")) {
	            alert.dismiss();
	        }
	    } catch (Exception e) {
	        
	    }
	}

	protected static void browserTermination() {
	    try {
	        driver.quit();
	    } catch (Exception e) {
	        
	    }
	}

	protected static void navigateToWindow(String navigateUrl) {
	    try {
	        driver.navigate().to(navigateUrl);
	    } catch (Exception e) {
	    }
	}

}
