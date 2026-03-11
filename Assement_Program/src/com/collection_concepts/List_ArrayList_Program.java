package com.collection_concepts;

import java.util.ArrayList;
import java.util.List;

public class List_ArrayList_Program {

	public static void arryaList(){
    
		   List<String> cars = new ArrayList<String>();
		
	   //add
		cars.add("BMW");
		cars.add("Audi");
		cars.add("Honda");
		cars.add("BMW"); // duplicates are allowed
		
				
        //List
		System.out.println("List: " + cars); 

		//Size
		System.out.println("\nSize: " + cars.size()); 

		//Get
		System.out.println("\n2nd car: " + cars.get(1)); 

		//Remove
		cars.remove("Honda");
		System.out.println("\nAfter remove: " + cars); 

			
		//Info
		System.out.println("\nIndex of :"+ cars.indexOf("BMW"));
		System.out.println("Index of :"+ cars.indexOf("Toyota"));
		
		//Contains
		System.out.println("\nContains BMW ? " + cars.contains("BMW"));
		System.out.println("Contains Farrai ? " + cars.contains("Farrai"));
		
		//Clear
		cars.clear();                     
		System.out.print("\nAfter Clear :"+cars);
		System.out.println("Size: " + cars.size()); 
		
		
		// Example with another list
        ArrayList<String> moreCars = new ArrayList<>();
        cars.add("Tesla");
        cars.add("VF");
        cars.add("Volvo");

        System.out.println("New list 'moreCars': " + cars);

        // addAll → adds all elements from another collection
        cars.addAll(cars);
        System.out.println("\nAfter addAll: " + cars);

        // retainAll → keeps ONLY elements that exist in both lists
        ArrayList<String> keepers = new ArrayList<>();
        keepers.add("BMW");
        keepers.add("Tesla");

        cars.retainAll(keepers);
        System.out.println("\nAfter retainAll (keep only BMW & Tesla): " + cars);

        // removeAll → removes all elements that are in the given collection
        cars.removeAll(keepers);
        System.out.println("\nAfter removeAll: " + cars); 
        System.out.println("After removeAll Size : " + cars.size());
    }
		
	 
	public static void main(String[] args) {
		
		arryaList();
	}
	
}