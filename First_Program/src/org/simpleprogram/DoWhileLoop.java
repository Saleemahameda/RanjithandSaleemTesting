package org.simpleprogram;

public class DoWhileLoop {

	void doWhlie() {

		char j = 'z';

		do {

			System.out.print(j + " ");
			j--;

		} while (j >= 'a');
	}

	public static void main(String[] arg) {
		DoWhileLoop first = new DoWhileLoop();
		first.doWhlie();

	}

}
