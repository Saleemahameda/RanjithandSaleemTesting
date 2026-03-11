package org.simpleprogram;

public class StringIntArrayDemo {
	
	void stringNonLiteralType() {
		
		String names[] = new String[4];
		
		names[0] = "Ramesh";
		names[1] = "Suresh";
		names[2] = "Mahesh";
		names[3] = "Naresh";

		System.out.println("String Array using for loop:");
		
		for (int i = 0; i < 2; i++) {
			System.out.println(names[i]);
		}
		System.out.println("String Array using for loop using length:");
		
		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]);
		}
		System.out.println("String Array using foreach loop:");
		
		for (String name : names) {
			System.out.println(name);
		}
	}
	void intLiteralType() {
		
		int numbers[] = { 10, 20, 30, 40, 50 };
		
		System.out.println("int Array using for loop:");
		
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
		}

		System.out.println("Access single element:");
		
		System.out.println(numbers[2]); 
	}

	public static void main(String[] args) {
		StringIntArrayDemo obj = new StringIntArrayDemo();
		obj.stringNonLiteralType();
		obj.intLiteralType();
	}
}
