package org.simpleprogram;

public class Multi_Arrays {
	void non_literalType() {

		char alphabet[][] = new char[4][3];

		alphabet[0][0] = 'A';
		alphabet[0][1] = 'B';
		alphabet[0][2] = 'C';

		alphabet[1][0] = 'D';
		alphabet[1][1] = 'E';
		alphabet[1][2] = 'F';

		alphabet[1][0] = 'G';
		alphabet[1][1] = 'H';
		alphabet[1][2] = 'I';

		alphabet[2][0] = 'J';
		alphabet[2][1] = 'k';
		alphabet[2][2] = 'L';

		alphabet[3][0] = 'M';
		alphabet[3][1] = 'N';
		alphabet[3][2] = 'O';

		System.out.println("Using normal for loop:");
		
		for (int i = 0; i < alphabet.length; i++) {

			for (int j = 0; j < alphabet[i].length; j++) {

				System.out.print(alphabet[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		System.out.println("Using foreach loop:");
		
		for (char rows[] : alphabet) {
			
			for (char columns : rows) {
				
				System.out.print(columns + " ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {

		Multi_Arrays array = new Multi_Arrays();
		array.non_literalType();

	}
}
