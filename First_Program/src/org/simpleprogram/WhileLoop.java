package org.simpleprogram;

public class WhileLoop {

	void whileLoopType() {

		char i = 'a';

		while (i <= 'z') {
			System.out.print(i + " ");
			i++;
		}
	}

	public static void main(String[] arg) {

		WhileLoop Loop = new WhileLoop();
		Loop.whileLoopType();
	}

}
