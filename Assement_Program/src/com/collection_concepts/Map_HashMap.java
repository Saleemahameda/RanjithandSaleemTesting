package com.collection_concepts;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class Map_HashMap {
	
	public static void main(String[] args) {
		
	Map<Integer, String>  Value = new HashMap<Integer, String>();

     Value.put(101, "Arun");
     Value.put(101, "Aravindh");
     Value.put(97, "Deepak");
     Value.put(98, "Deepak");
     Value.put(null, "Karthik");
     Value.put(null, "Harish");
     Value.put(95, null);
     Value.put(84, null);

     System.out.println(Value);

     System.out.println("\n***get***");

     String value = Value.get(null);
     System.out.println(value);

     System.out.println("\n***keySet***");

     Set<Integer> keySet = Value.keySet();
     System.out.println(keySet);

     System.out.println("\n***entrySet***");

     Set<Entry<Integer, String>> entrySet = Value.entrySet();
     System.out.println(entrySet);

     System.out.println("\n***foreach***");

     for (Entry<Integer, String> entry : entrySet) {
         System.out.println(entry);
     }
     
     System.out.println("\n***values***");
     
     Collection<String> values = Value.values();
     System.out.println(values);
     
     
     System.out.println("\n***containsKey***");
     
     boolean contains = Value.containsKey(101);
     System.out.println(contains);
     
     System.out.println("\n***containsValue***");
     
     boolean containsValue = Value.containsValue("harish");
     System.out.println(containsValue);
     
     System.out.println("\n***entrySet***");
     
     Set<Entry<Integer, String>> entrySet2 = Value.entrySet();
     System.out.println(entrySet2);
     
     
     
     
     
     
 }

}
