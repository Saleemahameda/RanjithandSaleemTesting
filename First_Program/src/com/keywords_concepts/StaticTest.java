package com.keywords_concepts;

public class StaticTest {

    public static void electronics() {   // Static method
        System.out.println("Mobile Battery");
        System.out.println("Laptop Charger");
    }

    protected void fashion() {           // Non-static method
        System.out.println("Mens wear");
        System.out.println("Womens wear");
    }

    public static int add() {

        int a = 10;
        int b = 20;
        int c = a + b;
        return c;
    }

    public static void main(String[] args) {

        // electronics();
        // fashion();  // requires object
        int c = add();
        System.out.println(c);
    }
}
