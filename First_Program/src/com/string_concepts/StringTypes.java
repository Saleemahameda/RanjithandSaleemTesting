package com.string_concepts;

public class StringTypes {
	
	

    void immutableType() {

        // Literal
        String s1 = "Java";
        String s2 = "java";

        System.out.println("Value present in s1: " + s1);
        System.out.println("Value present in s2: " + s2);

        // Memory Address
        System.out.println("Memory address of s1 : " + System.identityHashCode(s1));
        System.out.println("Memory address of s2 : " + System.identityHashCode(s2));

        s2 = s2.concat(" and Selenium");

        System.out.println("After concat value present in s2: " + s2);
        System.out.println("After concat memory address of s2 : " + System.identityHashCode(s2));
    }

    void mutableType() {

        StringBuffer sb1 = new StringBuffer("Car");
        StringBuffer sb2 = new StringBuffer("CAr");

        System.out.println("Value present in sb1: " + sb1);
        System.out.println("Value present in sb2: " + sb2);

        // Memory Address
        System.out.println("Memory address of sb1 : " + System.identityHashCode(sb1));
        System.out.println("Memory address of sb2 : " + System.identityHashCode(sb2));

        sb2 = sb2.append(" Price");

        System.out.println("After append value present in sb2: " + sb2);
        System.out.println("After append memory address of sb2 : " + System.identityHashCode(sb2));
    }

    public static void main(String[] args) {

        StringTypes st = new StringTypes();
        st.immutableType();
        //System.out.println("---------------------");
        st.mutableType();
        
    }
}
