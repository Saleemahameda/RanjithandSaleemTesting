package org.simpleprogram;

public class RelationalOperators {

    void equalTo() {
        int val1 = 60;
        int val2 = 50;
        System.out.println(val1 == val2); // false
    }

    void notEqualTo() {
        int val1 = 60;
        int val2 = 50;
        System.out.println(val1 != val2); // true
    }

    void lessThan() {
        int val1 = 60;
        int val2 = 50;
        System.out.println(val1 < val2); // false
    }

    void greaterThan() {
        int val1 = 60;
        int val2 = 50;
        System.out.println(val2 > val1); // false
    }

    void lessThanOrEqualTo() {
        int val1 = 60;
        int val2 = 50;
        System.out.println(val2 <= val1); // true
    }

    void greaterThanOrEqualTo() {
        int val1 = 60;
        int val2 = 50;
        System.out.println(val1 >= val2); // true
    }

    public static void main(String[] args) {
        RelationalOperators obj = new RelationalOperators();

        obj.equalTo();
        obj.notEqualTo();
        obj.lessThan();
        obj.greaterThan();
        obj.lessThanOrEqualTo();
        obj.greaterThanOrEqualTo();
    }
}
