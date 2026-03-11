package org.java_concepts;

public class VariableTopic {

    byte age = 50;          // Class variable with initialization
    float percent1;         // Class variable with declaration

    void sampleMethod1() {

        System.out.println(age);
        System.out.println(percent1);

        percent1 = 77.7f;
        System.out.println(percent1);
    }

    void sampleMethod2() {

        // percent1 = 88.8f;
        System.out.println(age);
        System.out.println(percent1);
    }

    void normalMethod3() {

        short value = 3000;   // Local variable with initialization
        System.out.println(value);

        long mobileNumber;    // Local variable without initialization
        // System.out.println(mobileNumber);
    }

    int num = 8000;

    void normalMethod4() {

        int num = 6000;

        // System.out.println(value);

        System.out.println(num);
        System.out.println(num);
        System.out.println(num);
    }

    public static void main(String[] args) {

        VariableTopic vt = new VariableTopic();

        vt.sampleMethod1();
        vt.sampleMethod2();
        vt.normalMethod4();
    }
}
