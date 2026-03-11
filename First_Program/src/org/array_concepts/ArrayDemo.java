package org.array_concepts;

public class ArrayDemo {

    void nonLiteralType() {

        // Datatype variableName[] = new Datatype[length];
        byte allId[] = new byte[6];   // Declaration and Memory allocation

        allId[0] = 101;   // Initialization
        allId[1] = 102;
        allId[2] = 103;
        allId[3] = 104;
        allId[0] = 111;
        allId[0] = 112;
        allId[3] = 113;
        allId[5] = 114;

        System.out.println("**Using forloop**");

        for (int i = 0; i < allId.length; i++) {
            System.out.println(allId[i]);
        }

        System.out.println("**Using foreachloop**");

        for (byte allIdValues : allId) {
            System.out.println(allIdValues);
        }
    }

    void literalType() {

        float percentages[] = {77.4f, 85.6f, 55.5f, 47.7f, 76.6f}; // Declaration and Initialization
        System.out.println(percentages[3]);
    }

    public static void main(String[] args) {

        ArrayDemo ad = new ArrayDemo();

        // ad.nonLiteralType();
        ad.literalType();
    }
}
