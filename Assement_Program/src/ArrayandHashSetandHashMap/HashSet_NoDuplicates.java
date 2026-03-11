package ArrayandHashSetandHashMap;

import java.util.HashSet;

public class HashSet_NoDuplicates {
	
	    public static void main(String[] args) {

	        HashSet<String> names = new HashSet<>();

	        names.add("Rahul");
	        names.add("Priya");
	        names.add("Rahul");        // duplicate → ignored
	        names.add("Amit");

	        System.out.println("HashSet: " + names);     // [Priya, Amit, Rahul]  (order not guaranteed)

	        System.out.println("Size: " + names.size()); // 3

	        // Check if contains
	        System.out.println("Contains Rahul? " + names.contains("Rahul")); // true
	    }
	}
	

