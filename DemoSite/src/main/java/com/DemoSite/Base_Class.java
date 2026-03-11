package com.DemoSite;



import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.logging.FileHandler;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {

    public static WebDriver driver;

    // =============================================
    // 1. Browser launch()
    // =============================================
    protected static WebDriver launchBrowser(String browserName) {
        if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        driver.manage().window().maximize();
        return driver;
    }

    // =============================================
    // 2. Close()
    // =============================================
    protected static void close() {
        driver.close();
    }

    // =============================================
    // 3. Quit()
    // =============================================
    protected static void quit() {
        driver.quit();
    }

    // =============================================
    // 4. Navigate to()
    // =============================================
    protected static void navigateTo(String url) {
        driver.navigate().to(url);
    }

    // =============================================
    // 5. Navigate back()
    // =============================================
    protected static void navigateBack() {
        driver.navigate().back();
    }

    // =============================================
    // 6. Navigate forward()
    // =============================================
    protected static void navigateForward() {
        driver.navigate().forward();
    }

    // =============================================
    // 7. Navigate refresh()
    // =============================================
    protected static void navigateRefresh() {
        driver.navigate().refresh();
    }

    // =============================================
    // 8. Get()
    // =============================================
    protected static void get(String url) {
        driver.get(url);
    }

    // =============================================
    // 9. Alert() - Simple Alert handling
    // =============================================
    protected static void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    protected static void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    protected static void sendKeysToAlert(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    protected static String getAlertText() {
        return driver.switchTo().alert().getText();
    }

    // =============================================
    // 10. Action (All methods from Action class)
    // =============================================
    protected static void actionMethod(WebElement element, String actionType) {
        Actions act = new Actions(driver);
        switch (actionType.toLowerCase()) {
            case "click":
                act.click(element).perform();
                break;
            case "rightclick":
                act.contextClick(element).perform();
                break;
            case "doubleclick":
                act.doubleClick(element).perform();
                break;
            case "movetoelement":
                act.moveToElement(element).perform();
                break;
        }
    }

    // =============================================
    // 11. Frames()
    // =============================================
    protected static void switchToFrame(int index) {
        driver.switchTo().frame(index);
    }

    protected static void switchToFrame(String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    protected static void switchToFrame(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    protected static void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // =============================================
    // 12. Robot()
    // =============================================
    protected static void robotKey(String keyAction) throws Exception {
        Robot robot = new Robot();
        if (keyAction.equalsIgnoreCase("enter")) {
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } else if (keyAction.equalsIgnoreCase("tab")) {
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);
        }
    }

    // =============================================
    // 13. Window handles()
    // =============================================
    protected static String getParentWindow() {
        return driver.getWindowHandle();
    }

    protected static void switchToChildWindow() {
        String parent = getParentWindow();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    protected static void switchToWindowByTitle(String title) {
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            if (driver.getTitle().contains(title)) {
                break;
            }
        }
    }

    // =============================================
    // 14. Drop down()
    // =============================================
    protected static void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    protected static void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    protected static void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }

    // =============================================
    // 15. Check box()
    // =============================================
    protected static void selectCheckbox(WebElement checkbox) {
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    // =============================================
    // 16. Is enable()
    // =============================================
    protected static boolean isEnabled(WebElement element) {
        return element.isEnabled();
    }

    // =============================================
    // 17. Is displayed()
    // =============================================
    protected static boolean isDisplayed(WebElement element) {
        return element.isDisplayed();
    }

    // =============================================
    // 18. Is selected()
    // =============================================
    protected static boolean isSelected(WebElement element) {
        return element.isSelected();
    }

    // =============================================
    // 19. Get options()
    // =============================================
    protected static void getAllOptions(WebElement element) {
        List<WebElement> options = new Select(element).getOptions();
        for (WebElement opt : options) {
            System.out.println(opt.getText());
        }
    }

    // =============================================
    // 20. Get title()
    // =============================================
    protected static String getTitle() {
        return driver.getTitle();
    }

    // =============================================
    // 21. Get current url()
    // =============================================
    protected static String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // =============================================
    // 22. Get text()
    // =============================================
    protected static String getText(WebElement element) {
        return element.getText();
    }

    // =============================================
    // 23. Get attribute()
    // =============================================
    protected static String getAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

    // =============================================
    // 24. Wait() - Explicit Wait
    // =============================================
    protected static void explicitWait(WebElement element, int seconds, String condition) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        switch (condition.toLowerCase()) {
            case "visible":
                wait.until(ExpectedConditions.visibilityOf(element));
                break;
            case "clickable":
                wait.until(ExpectedConditions.elementToBeClickable(element));
                break;
            case "selected":
                wait.until(ExpectedConditions.elementToBeSelected(element));
                break;
        }
    }

    // =============================================
    // 25. Take screenshot()
    // =============================================
    protected static void takeScreenshot(String fileName) {
        
    	TakesScreenshot js = (TakesScreenshot)driver ;
    	
    	
    		
    	}
    	

    // =============================================
    // 26. Scroll up and down()
    // =============================================
    protected static void scrollDown(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0," + pixels + ")");
    }

    protected static void scrollUp(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-" + pixels + ")");
    }

    protected static void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // =============================================
    // 27. Sendkeys()
    // =============================================
    protected static void sendKeys(WebElement element, String text) {
        element.sendKeys(text);
    }

    // =============================================
    // 28. Get first selected options()
    // =============================================
    protected static WebElement getFirstSelectedOption(WebElement element) {
        return new Select(element).getFirstSelectedOption();
    }

    // =============================================
    // 29. Get all selected options()
    // =============================================
    protected static List<WebElement> getAllSelectedOptions(WebElement element) {
        return new Select(element).getAllSelectedOptions();
    }

    // =============================================
    // 30. Is multiple()
    // =============================================
    protected static boolean isMultiple(WebElement element) {
        return new Select(element).isMultiple();
    }

    // =============================================
    // 31. Click()
    // =============================================
    protected static void click(WebElement element) {
        element.click();
    }

    // =============================================
    // 32. RadioButton()
    // =============================================
    protected static void selectRadioButton(WebElement radio) {
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    // =============================================
    // 33. Java Script Executor - All Methods
    // =============================================
    protected static void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected static void jsSendKeys(WebElement element, String text) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='" + text + "';", element);
    }

    protected static void jsScrollDown(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0," + pixels + ");");
    }

    protected static void jsScrollUp(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-" + pixels + ");");
    }

    protected static void jsScrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}