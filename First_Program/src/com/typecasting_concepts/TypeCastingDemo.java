package com.typecasting_concepts;

public class TypeCastingDemo {

    public static void wideningType() {

        byte a = 120;
        System.out.println("byte value: " + a);

        short b = a;
        System.out.println("byte value convert into short: " + b);

        int c = 25706;
        System.out.println("int value: " + c);

        double d = c;
        System.out.println("int value convert into double: " + d);
    }

    public static void narrowingType() {

        int a = 15000;
        System.out.println("int value: " + a);

        short b = (short) a;
        System.out.println("int value convert into short: " + b);

        double c = 3596.865;
        System.out.println("double value: " + c);

        long d = (long) c;
        System.out.println("double value convert into long: " + d);

        int e = 357;
        System.out.println("int value: " + e);

        byte f = (byte) e;
        System.out.println("int value convert into byte: " + f);

        // -128 , -127, -126, ......0, 1,2,.......127
    }

    public static void main(String[] args) {

        // wideningType();
        narrowingType();
    }
}