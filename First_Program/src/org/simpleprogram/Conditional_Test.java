package org.simpleprogram;

public class Conditional_Test {

	void if_TYpe() {

		Short number = 17;

		if (number >= 18) {
			System.out.println("Eligible to vote");
		} else {
			System.out.println("Not Eligible to vote");
		}
	}
	void elseiftype() {

		byte age = 13;
		if (age >= 18 && age <= 100) {
			System.out.println("CBFC Cerficated Adults Restricted to persons 18 years and above A");

		} else if (age >= 16 && age <= 17) {
			System.out.println("CBFC Cerficaated Parental Guidance for Children Below 16 Years  UA 16+ ");

		} else if (age >= 13 && age <= 15) {
			System.out.println("CBFC Cerficaated Parental Guidance for Children Below 13 Years  UA 13+ ");

		} else if (age >= 7 && age <= 12) {
			System.out.println("CBFC Cerficaated Parental Guidance for Children Below 13 Years  UA 7+ ");

		} else {
			System.out.println("Unrestricted Public Exhibition  U ");
		}
	}

	public static void main(String[] arg) {

		Conditional_Test find = new Conditional_Test();
		// find.if_TYpe();
		find.elseiftype();

	}

}
