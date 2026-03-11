package com.iptclass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CollectionConversion {
	
	 public static void method() {

	        //Array to List
	        String [] heroArray = {"Vijay","Ajith","Kamal","Ajith","Vijay"};
	        List<String> heroList = new ArrayList<>();

	        for(int i=0;i<heroArray.length;i++) {
	            heroList.add(heroArray[i]);
	        }

	        System.out.println(heroList);

	        //==========
	        List<String> heroList1 = new ArrayList<>(Arrays.asList(heroArray));
	        System.out.println(heroList1);

	        //List to Set
	        Set<String> heroSet = new LinkedHashSet<>(heroList1);
	        System.out.println(heroSet);

	        //Set to List
	        List<String> heroListNew = new ArrayList<>(heroSet);
	        System.out.println(heroListNew);
	        System.out.println(heroListNew.get(2));

	        //List to Array
	        Object[] array = heroList.toArray();
	        for(Object name:array) {
	            System.out.print(name+" ");
	        }
	    }

	    public static void main(String[] args) {
	        method();
	    }
	
}

//List - contains duplicates, index based, insertion order
//ArrayList - search & retrival easy
//LinkedList - insertion & Deletion is easy
//VectorList - Synchronised, thread safe and slow process

//Set - remove duplicates, only one null, random order, value based
//HashSet -
//LinkedHashSet - Insertion order
//TreeSet - No null , Ascending or sorting order

//Map - Key & value Pair
//key - one null, no duplicates
//value - allow duplicates
//HashMap
//LinkedHashMap - Insertion order
//TreeMap - No null, Ascending or sorting order
