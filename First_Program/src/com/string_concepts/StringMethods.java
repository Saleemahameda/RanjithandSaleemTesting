package com.string_concepts;

public class StringMethods {

    public static void main(String[] args) {

        String s = "Java and selenium";
        String s1 = "java and selenium";

        // 1st type
        System.out.println(s);

        System.out.println("**length**");
        System.out.println(s.length());

        // 2nd type
        int len = s1.length();
        System.out.println(len);

        System.out.println("**equals**");
        boolean equals = s.equals(s1);
        System.out.println(equals);

        System.out.println("**equalsIgnCase**");
        boolean equIgnCase = s.equalsIgnoreCase(s1);
        System.out.println(equIgnCase);

        System.out.println("**toUpperCase**");
        String upperCase = s.toUpperCase();
        System.out.println(upperCase);

        System.out.println("**startsWith**");
        boolean startsWith = s.startsWith("Java");
        System.out.println(startsWith);

        System.out.println("**contains**");
        boolean contains = s.contains(" ");
        System.out.println(contains);

        System.out.println("**indexOf**");
        int indexOf = s.indexOf("a");
        System.out.println(indexOf);
    }
}
