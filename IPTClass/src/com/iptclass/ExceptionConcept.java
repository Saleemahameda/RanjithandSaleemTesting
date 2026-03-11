package com.iptclass;

public class ExceptionConcept {

    public static void method1() throws InterruptedException {

        System.out.println("4+5");
        System.out.println('a');
        Thread.sleep(3000);
        System.out.println(4+5);
        System.out.println('A'+'B');
    }

    public static void method2() {

        try {
            System.out.println("4+5");
            System.out.println("'a'+'b'");
            Thread.sleep(3000);
            System.out.println(4+5);
            System.out.println('A'+'B');
        }
        catch(InterruptedException e) {
            System.out.println("Exception");
        }
    }

    public static void method3() throws ArithmeticException {

        System.out.println("4+5");
        System.out.println("'a'+'b'");
        System.out.println(4/0);
        System.out.println('A'+'B');
    }

    public static void method4() {

        try {
            System.out.println("4+5");
            System.out.println("'a'+'b'");
            System.out.println(4/0);
            System.out.println('A'+'B');
        }
        catch(ArithmeticException e) {
            System.out.println("Specific Exception");
        }
        catch(Exception e) {
            System.out.println("Generic Exception");
        }
    }

    public static void main(String[] args) throws Exception {

        method1();
    }
}