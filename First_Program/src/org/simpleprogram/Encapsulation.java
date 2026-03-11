package org.simpleprogram;

public class Encapsulation {

	private String Name="Ranjith";
	private String Account_Number="7287636382";
	private String PAN_Number="BAA2837389";

	void accountDetails() {

		System.out.println("BankName");
		System.out.println("IFSC Code");
		System.out.println("BranchAddress");

	}

	public static void main(String[] args) {

		Encapsulation obj = new Encapsulation();
		System.out.println(obj.Name);
		System.out.println(obj.Account_Number);
		System.out.println(obj.PAN_Number);
		obj.accountDetails();

	}

}