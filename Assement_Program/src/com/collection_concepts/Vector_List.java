package com.collection_concepts;

import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Vector_List {
	
	
	  public static void vectorList() {
		  
		  
		  List<Long> Phonenumber = new Vector<Long>();
		  
		  //add
		  Phonenumber.add(9886209871l);
		  Phonenumber.add(8052572603l);
		  Phonenumber.add(7654166151l);
		  Phonenumber.add(8052572603l);
		  Phonenumber.add(8052572602l);
		  
		  //List
			System.out.println("List: " + Phonenumber); 

			//Size
			System.out.println("\nSize: " + Phonenumber.size()); 

			//Get
			System.out.println("\n2nd car: " + Phonenumber.get(1)); 

			//Remove
			Phonenumber.remove(68.5);
			System.out.println("\nAfter remove: " + Phonenumber); 

				
			//Info
			System.out.println("\nIndex of  9886209871l :"+ Phonenumber.indexOf(9886209871l));
			System.out.println("Index of 8052572602l :"+ Phonenumber.indexOf(8052572602l));
			
			
			//Contains
			System.out.println("\nContains 7654166151l? " + Phonenumber.contains(7654166151l));
			System.out.println("Contains 9886209871l ? " + Phonenumber.contains(9886209871l));
			
			//Clear
			Phonenumber.clear();                     
			System.out.print("\nAfter Clear :"+Phonenumber);
			System.out.println("Size: " + Phonenumber.size()); 
			
			
			// Example with another list
	        List<Object> Addper = new LinkedList<Object>();
	        
	        Addper.add(599838801l);
	        Addper.add(898089280l);
	        Addper.add(306683683l);

	        System.out.println("New list 'moreCars': " + Addper);

	        // addAll → adds all elements from another collection
	        
	        Phonenumber.addAll(Phonenumber);
	        
	        System.out.println("\nAfter addAll: " + Addper);

	        // retainAll → keeps ONLY elements that exist in both lists
	        List<Long> keepers = new LinkedList<Long>();
	        keepers.add(9465416612l);
	        keepers.add(9265416612l);

	        Phonenumber.retainAll(keepers);
	        System.out.println("\nAfter retainAll (keep only BMW & Tesla): " + Phonenumber);

	        // removeAll → removes all elements that are in the given collection
	        Phonenumber.removeAll(keepers);
	        System.out.println("\nAfter removeAll: " + Phonenumber); 
	        System.out.println("After removeAll Size : " + Phonenumber.size());
	    }
			
		 
	  
	  public static void main(String[] args) {
		
		  vectorList();
	}

}
