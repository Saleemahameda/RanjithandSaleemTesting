package org.simpleprogram;

import java.util.Scanner;

public class Scanner_Statement {
	
	void ifElse() {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the Age");
		byte number = scan.nextByte();

		if (number >= 18) {
			System.out.println("Eligible age for voting");
		} else {
			System.out.println("Noteligible age for voting");
		}
	}

	void for_While_DoLoop() {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the Starting Number");
		int first = scan.nextInt();
		System.out.println("Enter the End Number");
		int end = scan.nextInt();
		System.out.println("-----------------");
		for (int i = first; i <= end; i++) {

			System.out.println(i);
		}
		System.out.println("\nUsing WHILE loop:");

		int a = first;

		while (a <= end) {

			System.out.println(a);

			a++;
		}

		System.out.println("\nUsing DO-WHILE loop:");
		int b = first;
		do {
			System.out.println(b);
			b--;
		} while (b >= end);

	}

	void nestedLoop() {

		Scanner scan = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int rows = scan.nextInt();

		System.out.println("Enter number of columns:");
		int columns = scan.nextInt();

		for (int i = 1; i <= rows; i++) {

			for (int j = 1; j <= columns; j++) {
				System.out.print(j + " ");
			}

			System.out.println();
		}
	}

	public static void main(String[] args) {

		Scanner_Statement obj = new Scanner_Statement();
		obj.ifElse();
		obj.for_While_DoLoop();
		obj.nestedLoop();

	}

}
