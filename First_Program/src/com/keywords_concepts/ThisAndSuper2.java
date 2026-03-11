package com.keywords_concepts;

public class ThisAndSuper2 extends ThisAndSuper1 {

    int num = 3000;

    public void normalMethod() {

        int num = 1000;

        System.out.println(num);        // 1000 (local variable)
        System.out.println(this.num);   // 3000 (current class variable)
        System.out.println(super.num);  // 5000 (parent class variable)
    }

    public void sub() {
        super.sub();
        System.out.println("Child Subtraction");
    }

    public static void main(String[] args) {

        ThisAndSuper2 ts = new ThisAndSuper2();
        ts.normalMethod();
        //ts.sub();
    }
}
