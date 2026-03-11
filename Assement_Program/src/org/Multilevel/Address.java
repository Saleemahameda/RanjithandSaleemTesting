package org.Multilevel;

public class Address extends AccountDetails{
	
	public void address() {
		
		System.out.println("23A,Santhome Road,Chennai");
		
	}
	
	public static void main(String[] args) {
		
		Address obj = new Address();
		obj.name_Of_Account();
		obj.account();
		obj.ifsc();
		obj.address();
	}

}
