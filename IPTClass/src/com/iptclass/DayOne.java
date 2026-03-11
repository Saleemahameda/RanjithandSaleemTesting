package com.iptclass;

public class DayOne extends ParentClass{

    public static void main(String [] a) {
    	
        System.out.println(name);
        DayOne object = new DayOne();//child cons - child obj
        ParentClass pObj = new DayOne(); // upcasting - implicit

        DayOne cObj= (DayOne) new ParentClass();// downcasting - ClassCastException
    }

    public static void main(int a) {
        System.out.println(a);
    }

    static String name;

    public static void main(String a) {
        System.out.println(45);
    }
}

// public private protected default
// Non Access Specifer - static final abstract
// return type - void , datatypes, collection
// primitive(8) & non primitive(2)

//OOPS
    //Encapsulation - Data+Code = Single entity
    //Abstraction
        //Inheritance - abstract method, Un implemented methods
        //abstract Class - both implemented and unimplemented method
            // abstract method and non abstract method
    //Inheritance -
        //Single, Multiple, Multi level,Hierarchical, Hybrid
    //Polymorphism
        //overloading - compile time polymorphism, static binding
        //overriding - run time polymorphism , dynamic binding