package org.simpleprogram;

public class NestedForLoop {

	void nestedfor() {

		for (int i = 1; i <= 5; i++) {
			for (int j = 9; j >= 5; j--) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}

	void nestedTested() {

		for (int i = 9; i >= 5; i--) {
			for (int j = 9; j >= i; j--) {
				System.out.print(j +"*  ");
			}
			System.out.println();
		}
	}

	void nestedTest() {

		for (int i = 1; i <= 4; i++) {
			for (int j = 77; j >= 73; j--) {
				System.out.print(j + "* ");

			}
			System.out.println();
		}

	}

	public static void main(String[] arg) {

		NestedForLoop loop = new NestedForLoop();
		loop.nestedfor();
		System.out.println("----------------------------------");
		loop.nestedTested();
		System.out.println("----------------------------------");
		loop.nestedTest();
		System.out.println("----------------------------------");

	}

}

//  9 8 7 6 5 
//  9 8 7 6 5 
//  9 8 7 6 5 
//  9 8 7 6 5 
//  9 8 7 6 5 
//
//
//