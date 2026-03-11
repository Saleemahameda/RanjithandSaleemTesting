package com.statements_topics;

public class JumpStatements {

	void breakType() {

		for (int i = 1; i <= 20; i++) {

			if (i == 7) {
				break;
			}
			System.out.println(i);
		}
	}
	void continueType() {

		for (int i = 1; i <= 10; i++) {

			if (i == 6 || i == 8) { // 8 == 6 && 8 == 8
				continue;
			}
			System.out.println(i);
		}
	}
	public static void main(String[] args) {

		JumpStatements js = new JumpStatements();

		js.breakType();
		
		System.out.println("---------------------------------");
		js.continueType();
	}
}
