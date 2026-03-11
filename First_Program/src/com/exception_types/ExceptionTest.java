package com.exception_types;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionTest {

    public void fileNotFoundType() throws FileNotFoundException {
        File f = new File("C:\\Users\\A. SHAJAHAN\\OneDrive\\Desktop");
        FileInputStream fis = new FileInputStream(f);
    }

    public void interruptedType() throws InterruptedException {
        System.out.println("Code 1");
        System.out.println("Code 2");
        System.out.println("Code 3");
        Thread.sleep(3000);
        System.out.println("Code 4");
        System.out.println("Code 5");
        System.out.println("Code 6");
    }

    public void arithmeticType() {
        System.out.println(50 + 20);
        System.out.println(500 - 120);
        System.out.println(10 * 3);
        try {
            System.out.println(20 / 0);
        } catch (Throwable e) {
            System.out.println(e);
            // e.printStackTrace();
        } finally {
            System.out.println("***Important Script***");
        }
        System.out.println(40 % 10);
        System.out.println(505 + 210);
        System.out.println(30 - 10);
    }

    public void nullPointerType() {
    	 String s = "Program";
         System.out.println(s.length());
         
        String s1 = null;
        System.out.println(s1.length());
       
    }

    public void stringIndexOfBoundType() {
        String s = "Java";
        System.out.println(s.charAt(6));
    }

    public void numberFormatType() {
        String price1 = "$100";
        int price2 = 100;
        System.out.println(price1 + price2);
        int price3 = Integer.parseInt(price1);
        System.out.println(price2 + price3);
    }

    public void sampleMethod() throws Exception {
        int age = 17;
        if (age >= 18) {
            System.out.println("***Eligible to vote***.");
        } else {
            throw new Exception("Not eligible to vote!!!");
        }
    }

    public static void main(String[] args) throws InterruptedException, Exception {
        ExceptionTest et = new ExceptionTest();
        // et.interruptedType();
        // et.arithmeticType();
         et.nullPointerType();
        // et.stringIndexOfBoundType();
        // et.numberFormatType();
        //et.sampleMethod();
    }
}