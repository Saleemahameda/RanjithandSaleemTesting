package com.polymorphism_topics;

public class PatientDetails{

	   public void patient(){
	       System.out.println("**********PatientDetails*********");
	     
	   }
	   	   
	   public void patient(String name){
	   
	          System.out.println("Name "+name);
	   }
	   public void patient(int patientID,long PatientPhoneNumber){
	         System.out.println("Patient ID "+patientID);
			 System.out.println("Phone NUmber "+ PatientPhoneNumber);
			 
	     }
	    public void patient( String bloodgroup ,char gender){

	        System.out.println("Blood Group "+bloodgroup);
	        System.out.println("Gender " +gender);		
	   
	   }
	    
	    public void patient(int age, String name, String condition) {
	        System.out.println("Patient Name: " + name);
	        System.out.println("Age: " + age + " years");
	        System.out.println("Medical Condition: " + condition);
	    }

    public static void main(String[] args) {
		
    	PatientDetails pd = new PatientDetails();
        pd.patient();                        
        pd.patient("Santhosh");                 
        pd.patient(10045, 8667574819L);         
        pd.patient("O+ve", 'M');                   
        pd.patient();
	}
}   