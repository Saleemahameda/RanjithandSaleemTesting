package org.simpleprogram;


public class OperatorsDemo {

    // --- Arithmetic Methods ---

    void addition() {
        byte a = 40;
        short b = 30;
        System.out.println("Addition: " + (a + b)); // 70
    }

    void subtraction() {
        byte a = 30;
        short b = 40;
        System.out.println("Subtraction: " + (a - b)); // -10
    }

    void multiplication() {
        byte a = 20;
        short b = 30;
        System.out.println("Multiplication: " + (a * b)); // 600
    }

    void division() {
        byte a = 20;
        short b = 40;
        System.out.println("Division (Quotient): " + (a / b)); // 0
    }

    

    public static void main(String[] args) {      
        OperatorsDemo obj = new OperatorsDemo();        
        obj.addition();
        obj.subtraction();
        obj.multiplication();
        obj.division();
        
        
    }
}