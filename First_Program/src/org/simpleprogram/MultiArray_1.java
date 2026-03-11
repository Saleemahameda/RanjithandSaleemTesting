package org.simpleprogram;

public class MultiArray_1 {
	void literalType_2() {

		String names[][] = { { "Liam", "Noah", "Levi" },
							{ "Ezra", "Luca", "Finn" },
							{ "Milo", "Arlo", "Jude" } };
		System.out.println("----------------------");
		System.out.println(names[1][2]); // Finn
        
		
		System.out.println("Using normal for loop:");
		System.out.println("----------------------");
		
		
		for (int i = 0; i < 3; i++) {

			for (int j = 0; j < 3; j++) {

				System.out.print(names[i][j] + "  ");
			}
			System.out.println();
		}
		
		
		System.out.println("Using normal for loop:");
		System.out.println("-----------------------");
		
		
		for (int i = 0; i < names.length; i++) {

			for (int j = 0; j < names[i].length; j++) {

				System.out.print(names[i][j] + " ");
			}
			System.out.println();
		}

		System.out.println("Using foreach loop:");
		System.out.println("-----------------------");

		for (String rows[] : names) {

			for (String columns : rows) {

				System.out.print(columns + " ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {

		MultiArray_1 literel = new MultiArray_1();
		literel.literalType_2();
	}
}
