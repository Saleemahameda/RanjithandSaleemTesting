package com.polymorphism_topics;

public class Flipkart_2 extends Flipkart_1 {
    // This OVERRIDES the no-arg mobiles() method
    @Override
    public void mobiles() {
        System.out.println("Samsung");
        System.out.println("M Series");
    }

    // This is just another overloaded version (optional)
    public void mobiles(String features, int inches, String colour) {
        System.out.println("Features: " + features);
        System.out.println("Inches: " + inches);
        System.out.println("Colour: " + colour);
    }
}