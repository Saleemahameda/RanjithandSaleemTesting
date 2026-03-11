package com.collection_concepts;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapTest {

    public static void main(String[] args) {

        Map<Integer, String> m = new HashMap<Integer, String>();

        m.put(101, "Arun");
        m.put(101, "Aravindh");
        m.put(97, "Deepak");
        m.put(98, "Deepak");
        m.put(null, "Karthik");
        m.put(null, "Harish");
        m.put(95, null);
        m.put(84, null);

        System.out.println(m);

        System.out.println("***get***");

        String value = m.get(null);
        System.out.println(value);

        System.out.println("***keySet***");

        Set<Integer> keySet = m.keySet();
        System.out.println(keySet);

        System.out.println("***entrySet***");

        Set<Entry<Integer, String>> entrySet = m.entrySet();
        System.out.println(entrySet);

        System.out.println("***foreach***");

        for (Entry<Integer, String> entry : entrySet) {
            System.out.println(entry);
        }
    }
}