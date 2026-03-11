package com.iptclass;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class RobotScreenshotExample {

    public static void main(String[] args) throws AWTException, IOException {

    	WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com/");
    	
        Date currentDate = new Date();
        String fileName = currentDate.toString().replace(" ", "_").replace(":", "_");

        Robot robot = new Robot();
        Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
        BufferedImage desktopImage = robot.createScreenCapture(screenRect);

        File file = new File("./Screenshot/Desktop_" + fileName + ".png");
        ImageIO.write(desktopImage, "png", file);

        System.out.println("Desktop screenshot captured successfully");
    }
}