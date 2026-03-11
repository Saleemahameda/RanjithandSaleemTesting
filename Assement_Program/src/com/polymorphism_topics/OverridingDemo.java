package com.polymorphism_topics;


	public class OverridingDemo {
		
	    public static void main(String[] args) {
	    	
	    	
	        Animal myDog = new Dog();
	        myDog.makeSound();   

	        Animal myCat = new Cat();
	        myCat.makeSound();   

	       
	        Dog directDog = new Dog();
	        directDog.makeSound();  
	    }
	}
