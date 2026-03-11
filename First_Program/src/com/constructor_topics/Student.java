package com.constructor_topics;

public class Student {

    // Fields (you can add more if needed)
    String name;
    int id;
    long mobNumber;
    char gender;
    char initial;

    // 1. Default / No-arg constructor
    public Student() {
        System.out.println("Student Details");
    }

    // 2. Parameterized - name only (calls default)
    public Student(String name) {
    	
        this();  // calls default constructor
  
        System.out.println("Student Name: " + name);
    }

    // 3. Parameterized - id and mobile (calls name constructor)
    public Student(int i, long l) {
    	
        this("Santhosh");  // calls the name constructor
        
        System.out.println("Student id: " + i);
        System.out.println("Student MobNumber: " + l);
    }

    // 4. Parameterized - gender and initial (calls id+mobile constructor)
    public Student(char c1, char c2) {
    	
        this(14, 96685274121L);  // chains to id + mobile constructor
    
        System.out.println("Student Gender: " + c1);
        System.out.println("Student Initial: " + c2);
    }

    // Normal (non-static) method
    public void normalMethod() {
        System.out.println("Completed");
    }

    // Main method
    public static void main(String[] args) {
        Student s = new Student('M', 'A');
        s.normalMethod();
    }
}