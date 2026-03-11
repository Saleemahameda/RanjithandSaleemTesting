package com.abstraction_topics;

public class StudentMark extends Stundent{
	
	
	public void stundentNumber() {
		
	System.out.println("Number");
	
	}
	
	public void studentInternalMarks() {
		
		System.out.println("Mark");
		
	}
	
	
	public static void main(String[] args) {
		StudentMark ibj = new StudentMark();
		ibj.stundentName();
		ibj.stundentInitial();
		ibj.studentInternalMarks();
		
	}
}
