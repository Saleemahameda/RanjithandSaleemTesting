package org.simpleprogram;

import java.util.Scanner;

public class Scanner_SeparateMethods {

    Scanner scan = new Scanner(System.in);
    
    void inputDetails() {

        System.out.println("Enter your name:");
        String name = scan.nextLine();

        System.out.println("Enter your roll number:");
        int rollNo = scan.nextInt();

        System.out.println("Enter your percentage:");
        float percent = scan.nextFloat();

        System.out.println("Enter your initial:");
        char initial = scan.next().charAt(0);
        
        System.out.println("Enter your Phone number");
        long phone = scan.nextLong();
        
        System.out.println("Enter Street number");
        byte street = scan.nextByte();
        
        System.out.println("Enter Flat ");
        double flat = scan.nextDouble();
        
        System.out.println("Enter ");

        System.out.println("\n--- Student Details ---");
        System.out.println("Name       : " + name);
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Percentage : " + percent);
        System.out.println("Initial    : " + initial);
        System.out.println("Phone Number : " +phone);
        System.out.println("Street Number : " +street);
        System.out.println("Flats : " +flat);

    }

   
    public static void main(String[] args) {

        Scanner_SeparateMethods obj = new Scanner_SeparateMethods();

        obj.inputDetails();
        ;
    }
}
