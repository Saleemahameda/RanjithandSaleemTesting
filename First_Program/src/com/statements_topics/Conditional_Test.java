package com.statements_topics;

public class Conditional_Test {

	void if_Type() {

		short marks = 29;

		if (marks >= 35) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	void elseIfType() {

		int marks = 85;

		if (marks > 85 && marks <= 100) {
			System.out.println("Grade A");
		} else if (marks > 70 && marks <= 85) {
			System.out.println("Grade B");
		} else if (marks > 55 && marks <= 70) {
			System.out.println("Grade C");
		} else if (marks > 40 && marks <= 55) {
			System.out.println("Grade D");
		} else {
			System.out.println("Fail");
		}
	}

	void nestedIfType() {

		int a = 50, b = 60, c = 70;

		if (b >= a) { // Outer if
			System.out.println("Data 1");
			if (b > c) { // Inner if
				System.out.println("Data 2");
			} else { // Inner else
				System.out.println("Data 4");
			}
		} else { // Outer else
			System.out.println("Data 3");
		}
	}

	public static void main(String[] args) {

		Conditional_Test ct = new Conditional_Test();
		// ct.if_Type();
		// ct.elseIfType();
		ct.nestedIfType();
	}
}
