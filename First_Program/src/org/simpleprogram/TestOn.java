package org.simpleprogram;



public class TestOn {
    
	
	
	static void countVowelsAndConsonants_UsingIndexOf() {
		
		String input = "JAVA and Selenium";

	    int vowels = 0;
	    int consonants = 0;

	    input = input.toLowerCase();
	    String vowelSet = "aeiou";

	    for (int i = 0; i < input.length(); i++) {

	        char ch = input.charAt(i);

	        if (ch >= 'a' && ch <= 'z') {
	            if (vowelSet.indexOf(ch) != -1) {
	                vowels++;
	            } else {
	                consonants++;
	            }
	        }
	    }

	    System.out.println("Vowels: " + vowels);
	    System.out.println("Consonants: " + consonants);
	}
	
	static void findDuplicateChars() {
		
		String input = "JAVA and Selenium";

	    char[] chars = input.toCharArray();

	    for (int i = 0; i < chars.length; i++) {
	        int count = 1;

	        for (int j = i + 1; j < chars.length; j++) {
	            if (chars[i] == chars[j] && chars[i] != ' ') {
	                count++;
	                chars[j] = '0';
	            }
	        }

	        if (count > 1 && chars[i] != '0') {
	            System.out.println(chars[i] + " : " + count);
	        }
	    }
	}


	   public static void main(String[] args) {
		
		   TestOn obj = new TestOn();
		   obj.countVowelsAndConsonants_UsingIndexOf();
		   obj.findDuplicateChars();
	}
}