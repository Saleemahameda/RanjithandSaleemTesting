package org.array_concepts;

public class MultiArrayTest {

    void nonLiteralType() {

       
        int table[][] = new int[3][3];  // Declaration and Memory allocation

        table[0][0] = 100;
        table[0][1] = 200;
        table[0][2] = 300;

        table[1][0] = 400;
        table[1][1] = 500;
        table[1][2] = 600;

        table[2][0] = 700;
        table[2][1] = 800;
        table[2][2] = 900;

        for (int i = 0; i < table.length; i++) {

            for (int j = 0; j < table.length; j++) {
            	
                System.out.print(table[i][j] + " ");
            }

            System.out.println();
        }
    }

    void literalType() {

        short matrix[][] = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        // System.out.println(matrix[2][0]);

        for (short rows[] : matrix) {        // Outer for

            for (short columns : rows) {     // Inner for
                System.out.print(columns + " ");// 10 20 30
                                                // 40 50 60
                                                // 70 80 90
                
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        MultiArrayTest ma = new MultiArrayTest();

        ma.nonLiteralType();
        System.out.println("-------------------");
        ma.literalType();
    }
}
