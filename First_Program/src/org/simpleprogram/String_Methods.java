package org.simpleprogram;

public class String_Methods {
	
	public static void main (String[]args){

	     String w = "Selenium with Java automation testing";
	     String w2 = "Selenium with java automation testing ";
	     String w1= "   selenium with java Automation Testing  " ;
	     String w3=" ";
	    
	    System.out.println(w);

	    System.out.println("******length******");
	    System.out.println(w.length());
	    
	    int length = w.length();
	    System.out.println(length);
	    
	    System.out.println("**********equals********");
	    boolean equals = w.equals(w1);
	    System.out.println(equals);

	    System.out.println("*****equalsIgnCase******");
	    boolean equIgnoreCase = w.equalsIgnoreCase(w2);
	    System.out.println(equIgnoreCase);

	    System.out.println("******toUpperCase****");
	    String upperCase = w.toUpperCase();
	    System.out.println(upperCase);

	    System.out.println("******stratsWith******");
	    boolean startsWith =w.startsWith("with");
	    System.out.println(startsWith);

	    System.out.println("*******Contains********");
	    Boolean contains = w.contains("automation"); 
	    System.out.println(contains);

	    System.out.println("********indexof********");
	    int indexof= w.indexOf("t");
	    System.out.println(indexof);
 
  
	    System.out.println("******toLowerCase*******");
	    String lowerCase = w.toLowerCase();
	    System.out.println(lowerCase);
	    
	    System.out.println("*********endWith*********");
	    boolean endsWith = w.endsWith("testing");
	    System.out.println(endsWith);
	    
	    System.out.println("********lastIndexOf******");
	    int lastIndexOf = w.lastIndexOf("t");
	    System.out.println(lastIndexOf);
	    
	    System.out.println("********charAt***********");
	    char charAt = w.charAt(7);
	    System.out.println(charAt);
	    
	    System.out.println("*********replace*********");
	    String replace = w.replace("Java", "Python");
	    System.out.println(replace);
	    
	    System.out.println("************substring********");
	    String substring = w.substring(5,20);
	    System.out.println(substring);
	    
	    System.out.println("************Empty*************");
	    boolean empty = w3.isEmpty();
	    boolean blank = w2.isBlank();
	    System.out.println(empty);
	    System.out.println(blank);
	    
	    System.out.println("************split*************");
	    String[] split = w.split(" ");
	    
	    //foreachloop
	    for(String wordlist : split) {
	    	System.out.println(wordlist);
	    }
	        	    
	    System.out.println("**************trim*************");
	    String trim = w1.trim();
	    System.out.println(trim);
	    
	    System.out.println("***************concat***********");
	    String concat = w.concat(w1);
	    System.out.println(concat);
	    System.out.println("***************concatWithTrim***********"); 
	    String concat2 = w.concat(w1.trim());
	    System.out.println(concat2);
	    
	    
	    
	}

}
