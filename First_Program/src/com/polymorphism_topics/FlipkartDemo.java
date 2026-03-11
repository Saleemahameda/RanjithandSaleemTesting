package com.polymorphism_topics;

public class FlipkartDemo {
	// Better to have a separate class with main
	public static void main(String[] args) {
		// Runtime polymorphism (overriding in action)
		
		Flipkart_1 obj = new Flipkart_2(); // Parent reference, child object
		obj.mobiles(); // → calls Flipkart_2 version

		// Direct child object
		Flipkart_2 f2 = new Flipkart_2();
		f2.mobiles(); // Samsung version
		f2.mobiles("Good camera, 5G", 6, "Blue"); // overloaded call
	}
}
