package org.simpleprogram;

public class Looping_Test {

	void addLoop() {

		for (char a = 'a'; a <= 'z'; a++) {
			System.out.print(a);
		}
	}
	void subLoop() {
		for (char a = 'z'; a >= 'a'; a--) {
			System.out.println(a);
		}
	}
	
	void testing() {
		
		for(int i =88 ; i>=55 ; i--) {
			System.out.println(i);
		}
	}
	public static void main(String[] arg) {

		Looping_Test test = new Looping_Test();
		//test.addLoop();
		//test.subLoop();
		test.testing();
	}

}
