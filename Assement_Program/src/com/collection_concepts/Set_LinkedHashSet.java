package com.collection_concepts;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Set_LinkedHashSet {

public static void main(String[] args) {
		
		Set <Object> name = new LinkedHashSet<Object>();
		
		
		System.out.println("**********Add*************");
		name.add("kumaran");
		name.add("Ravi");
		name.add("ramesh");
		name.add("Kumaran");
		name.add(null);
		name.add("jana");
		
		System.out.println(name);
		
		System.out.println("\n**********Foreach*************");
		
		//foreach
		
		for(Object nameprint: name ) {
			
			System.out.println(nameprint);
			
		}
			
		
		System.out.println("\n***********Size*********");
		int namecount = name.size();
		System.out.println(namecount);
		
		System.out.println("\n***********Remove*********");
		System.out.println("Before remove, values in Name: " + name);
		boolean removed = name.remove(null);   // ← this is the fix
        System.out.println("Was null removed? " + removed);
        System.out.println("After remove, values in Name : " + name);
		
		System.out.println("\n*********Contains**********");
		boolean containsJana = name.contains("jana");
        System.out.println("Contains 'jana'? " + containsJana);
        
        System.out.println("\n*********Clear*************");
        System.out.println("Before Clear, values in Name: " + name);
      //  name.clear();
        System.out.println("Before Clear, values in Name: " + name);
        
        Set <Object> namelist =new HashSet<Object>();
        namelist.add("ranjith");
        namelist.add("ranjith");
        namelist.add(334.4);
        namelist.add(null);
        namelist.add(98);
        
        System.out.println("\n*********addall*************");
        System.out.println("Before add the list name :"+ name);
        name.addAll(namelist);
        System.out.println("After add the list name :"+ name);
        
        System.out.println("\n**********retainAll**********");
        System.out.println("Before retainAll values in l: " + name);
        name.retainAll(namelist);
        System.out.println("After retainAll values in l: " + name);
        
        
        System.out.println("\n**********Removeall**********");
        System.out.println("Before removeAll values in l: " + name);
        name.removeAll(name);
        System.out.println("After removeAll values in l: " + name);
        
        
        	
        	
        }
        
        
        
        
	
}
