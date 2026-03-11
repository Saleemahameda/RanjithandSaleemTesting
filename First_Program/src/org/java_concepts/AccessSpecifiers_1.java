package org.java_concepts;

public class AccessSpecifiers_1 {

    public void method_1() {
        System.out.println("Public");
    }

    private void method_2() {
        System.out.println("Private");
    }

    protected void method_3() {
        System.out.println("Protected");
    }

    void method_4() {
        System.out.println("Default");
    }

    public static void main(String[] args) {

        AccessSpecifiers_1 as = new AccessSpecifiers_1();
        as.method_1();
        as.method_2();
        as.method_3();
        as.method_4();
    }
}
