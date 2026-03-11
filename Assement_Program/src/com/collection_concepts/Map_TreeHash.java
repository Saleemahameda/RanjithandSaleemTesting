package com.collection_concepts;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

public class Map_TreeHash {
	
	public static void main(String[] args) {
		
		Map<Integer, String>  data = new TreeMap<Integer, String>();
		
		data.put(101, "Arun");
	     data.put(101, "Aravindh");
	     data.put(97, "Deepak");
	     data.put(98, "Deepak");
	   //  data.put(null, "Karthik");
	   //  data.put(null, "Harish");
	     data.put(95, null);
	     data.put(84, null);

	     System.out.println(data);

	     System.out.println("\n***Size***");

	    int size = data.size();
	     System.out.println(size);
	     
	     System.out.println("\n***get***");
	     String string = data.get(95);
	     System.out.println(string);
	         

	     System.out.println("\n***keySet***");

	     Set<Integer> keySet = data.keySet();
	     System.out.println(keySet);

	     System.out.println("\n***entrySet***");

	     Set<Entry<Integer, String>> entrySet = data.entrySet();
	     System.out.println(entrySet);

	     System.out.println("\n***foreach***");

	     for (Entry<Integer, String> entry : entrySet) {
	         System.out.println(entry);
	     }	     
	     
	     	 	     
	     System.out.println("\n***containsKey***");
	     
	     boolean contains = data.containsKey(101);
	     System.out.println(contains);
	     
	     System.out.println("\n***containsdata***");
	     
	     boolean containsdata = data.containsValue("harish");
	     System.out.println(containsdata);
	     
	     System.out.println("\n***entrySet***");
	     
	     Set<Entry<Integer, String>> entrySet2 = data.entrySet();
	     System.out.println(entrySet2);
	     
	     
	     
	     
		
		
	}
	

}
