package com.polymorphism_topics;

class Flipkart_1 {
    public void mobiles() {
        System.out.println("Vivo");
        System.out.println("T4 5G");
    }

    // This is overloaded (not overridden)
    public void mobiles(String features, int inches, String colour) {
        System.out.println(features);
        System.out.println(colour);
        System.out.println(inches);
    }
}



