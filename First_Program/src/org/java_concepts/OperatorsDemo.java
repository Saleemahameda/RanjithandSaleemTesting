package org.java_concepts;

public class OperatorsDemo {

	void arithmeticType() {

		byte a = 30; // Initialization --> Comment line
		short b = 10;

		System.out.println(a + b); // 40
		System.out.println(a - b); // 20
		System.out.println(a * b); // 300
		System.out.println(a / b); // Quotient 3
		System.out.println(a % b); // Remainder 0

	}

	void assignmentType() {

		short c = 10;
		short d = 5;

		System.out.println(c += d); // c = c + d ==> 15 = 10 + 5
		System.out.println(c -= d); // c = c - d ==> 10 = 15 - 5
		System.out.println(c *= d); // c = c * d ==> 50 = 10 * 5
		System.out.println(c /= d); // c = c / d ==> 10 = 50 / 5
		System.out.println(c %= d); // c = c % d ==> 0 = 10 % 5

	}

	void relationalType() {

		int val1 = 60;
		int val2 = 50;

		System.out.println(val1 == val2); // f
		System.out.println(val1 != val2); // t
		System.out.println(val1 < val2); // f
		System.out.println(val2 > val1); // f
		System.out.println(val2 <= val1); // t
		System.out.println(val1 >= val2); // t

	}

	void logicalType() {

		int x = 55, y = 45;

		System.out.println(x != y && y <= x); // t
		System.out.println(x == y || y <= x); // t
		System.out.println(!(x == y && y <= x)); // !(f) -> t
	}

	public static void main(String[] args) {

		OperatorsDemo obj = new OperatorsDemo();
		// obj.arithmeticType();
		// obj.assignmentType();
		obj.relationalType();
		obj.logicalType();

	}
}