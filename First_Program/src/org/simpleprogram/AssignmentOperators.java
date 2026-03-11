package org.simpleprogram;

public class AssignmentOperators {

    void addition() {
        short c = 10;
        short d = 5;
        c += d;
        System.out.println("Addition: " + c); //15
    }

    void subtraction() {
        short c = 10;
        short d = 5;
        c -= d;
        System.out.println("Subtraction: " + c); //5
    }

    void multiplication() {
        short c = 10;
        short d = 5;
        c *= d;
        System.out.println("Multiplication: " + c); //50
    }

    void division() {
        short c = 10;
        short d = 5;
        c /= d;
        System.out.println("Division: " + c); //2
    }

    void modulus() {
        short c = 10;
        short d = 5;
        c %= d;
        System.out.println("Modulus: " + c); //0
    }

    public static void main(String[] args) {
        AssignmentOperators obj = new AssignmentOperators();

        obj.addition();
        obj.subtraction();
        obj.multiplication();
        obj.division();
        obj.modulus();
    }
}
