package com.collection_concepts;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {

    public static void main(String[] args) {

        Set<Object> s = new HashSet<Object>(); // Ctrl+shift+o

        s.add(15890);
        s.add(56.85);
        s.add("Laptop");
        s.add('%');
        s.add(null);
        s.add(null);
        s.add(15890);
        s.add(56.85);
        s.add(null);

        System.out.println(s);
    }
}