package com.collection_concepts;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Linked_list {
	
	public static void likedList() {
	
	     List<Double> persnetage = new LinkedList<Double>();
	
	         //add
	     persnetage.add(98.5);
	     persnetage.add(85.9);
	     persnetage.add(78.5);
	     persnetage.add(68.5);
	     persnetage.add(78.5);
			
			
					
	        //List
			System.out.println("List: " + persnetage); 

			//Size
			System.out.println("\nSize: " + persnetage.size()); 

			//Get
			System.out.println("\n2nd car: " + persnetage.get(1)); 

			//Remove
			persnetage.remove(68.5);
			System.out.println("\nAfter remove: " + persnetage); 

				
			//Info
			System.out.println("\nIndex of  68.5 :"+ persnetage.indexOf(68.5));
			System.out.println("Index of 85.9 :"+ persnetage.indexOf(85.9));
			
			
			//Contains
			System.out.println("\nContains 68.5? " + persnetage.contains(68.5));
			System.out.println("Contains 98.5 ? " + persnetage.contains(98.5));
			
			//Clear
			persnetage.clear();                     
			System.out.print("\nAfter Clear :"+persnetage);
			System.out.println("Size: " + persnetage.size()); 
			
			
			// Example with another list
	        List<Double> Addper = new LinkedList<Double>();
	        
	        Addper.add(33.90);
	        Addper.add(25.0);
	        Addper.add(30.5);

	        System.out.println("New list 'moreCars': " + Addper);

	        // addAll → adds all elements from another collection
	        persnetage.addAll(Addper);
	        System.out.println("\nAfter addAll: " + Addper);

	        // retainAll → keeps ONLY elements that exist in both lists
	        List<Double> keepers = new LinkedList<Double>();
	        keepers.add(22.4);
	        keepers.add(10.5);

	        persnetage.retainAll(keepers);
	        System.out.println("\nAfter retainAll (keep only BMW & Tesla): " + persnetage);

	        // removeAll → removes all elements that are in the given collection
	        persnetage.removeAll(keepers);
	        System.out.println("\nAfter removeAll: " + persnetage); 
	        System.out.println("After removeAll Size : " + persnetage.size());
	    }
			
		 
		public static void main(String[] args) {
			
			likedList();
		}
		
	}


