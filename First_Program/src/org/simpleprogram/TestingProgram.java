package org.simpleprogram;

public class TestingProgram {

	void StringCompiler() {

		String w = "Java and Selenium";

		String[] get = w.split(" ");

		for (int i = get.length - 1; i >= 0; i--) {

			System.out.println(get[i]);

		}

	}

	void Matrix() {

		for (int i = 8; i >= 4; i--) {

			for (int j = 8; j >= i; j--) {

				System.out.print(j + " *  ");
			}
			System.out.println();
		}

	}

	void Bracket() {

		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(")");
			}
			System.out.println();
		}
		for (int i = 3; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print("(");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		TestingProgram obj = new TestingProgram();
		System.out.println(" ");
		obj.StringCompiler();
		System.out.println("------------------------------");
		obj.Matrix();
		System.out.println("------------------------------");
		obj.Bracket();

	}

}
