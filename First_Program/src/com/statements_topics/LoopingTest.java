package com.statements_topics;

public class LoopingTest {

	void forType() {

		for (int a = 10; a >= 1; a--) {
			System.out.println(a);
		}
	}
	void for_Type() {
		for (int b = 10; b <= 20; b++) {
			System.out.print(b);
		}
	}
	void nestedForType() {

	        for (int i = 1; i <= 4; i++) {   // Outer for, rows

	            // i = 3

	            for (int j = 1; j <= 5; j++) {   // Inner for, columns

	                // i = 3, j = 1
	                System.out.print(i + " ");   // Concatenation
	                // 1 1 1 1 1
	                // 2 2 2 2 2
	                // 3 3 3 3 3
	            }

	            System.out.println();
	        }
	    }

	    void whileType() {

	        byte c = 15;

	        while (c >= 20) {    // 15 >= 20
	            c++;             // 21
	            System.out.println(c); // 21
	        }
	    }

	    void doWhileType() {

	        int d = 20;

	        do {
	            System.out.println(d);
	            d++;
	        } while (d >= 25);
	    }

	    public static void main(String[] args) {

	        LoopingTest lt = new LoopingTest();

	        // lt.forType();
	         lt.nestedForType();
	       // lt.whileType();
	        //lt.doWhileType();
	    }
	}

	
	
