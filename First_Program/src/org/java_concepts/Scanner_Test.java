package org.java_concepts;

import java.util.Scanner;

public class Scanner_Test {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scan.nextLine();
        System.out.println(name);

        System.out.println("Enter your rollnumber: ");
        int rollnumber = scan.nextInt();
        System.out.println(rollnumber);

        System.out.println("Enter your percentage: ");
        float percent = scan.nextFloat();
        System.out.println(percent);

        System.out.println("Enter your initial: ");
        char initial = scan.next().charAt(4);
        System.out.println(initial);
    }
}