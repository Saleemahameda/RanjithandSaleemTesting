package com.collection_concepts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class List_Demo {

    public static void arrayList() {

        List<Integer> l = new ArrayList<Integer>();

        l.add(15999);
        l.add(25999);
        l.add(24000);
        l.add(15999);
        l.add(25999);
        l.add(7999);

        System.out.println(l);

        System.out.println("***size***");

        int size = l.size();
        System.out.println(size);

        System.out.println("***get***");

        Integer value = l.get(5);
        System.out.println(value);

        System.out.println("***Using forloop***");

        for (int i = 0; i < l.size(); i++) {
            System.out.println(l.get(i));
        }

        System.out.println("***Using foreach loop***");

        for (Integer allValues : l) {
            System.out.println(allValues);
        }

        System.out.println("***Using Iterator***");

        Iterator<Integer> i = l.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        System.out.println("***set***");

        System.out.println("Before set, values in l: " + l);
        l.set(2, 64000);
        System.out.println("After set, values in l: " + l);

        System.out.println("***remove***");

        System.out.println("Before remove, values in l: " + l);
        l.remove(3);
        System.out.println("After remove, values in l: " + l);

        System.out.println("***indexOf***");

        int indexOf = l.lastIndexOf(25999);
        System.out.println("Index position of 25999: " + indexOf);

        System.out.println("***contains***");

        boolean contains = l.contains(15000);
        System.out.println(contains);

        // System.out.println("***clear***");
        // l.clear();
        // System.out.println("After clear values in l: " + l);

        List<Integer> li = new ArrayList<Integer>();
        li.add(55);
        li.add(65);
        li.add(75);

        System.out.println("Recent values present in l: " + l);
        System.out.println("Values present in li: " + li);

        System.out.println("***addAll***");
        l.addAll(li);
        System.out.println("After addAll values in l: " + l);

        System.out.println("***retainAll***");
        l.retainAll(li);
        System.out.println("After retainAll values in l: " + l);

        System.out.println("***removeAll***");
        l.removeAll(li);
        System.out.println("After removeAll values in l: " + l);
    }

    public static void main(String[] args) {
        arrayList();
        // method2();
    }
}