package org.constructor_topics;

public class EmployeeName {

	String name;
	int id;
	long moblienumber;
	String Deparement;
	char gender;

	public EmployeeName() {

		System.out.println("****Employee Details****");

	}

	public EmployeeName(String name) {
        this();   
		System.out.println("Employee Name :" + name);

	}

	public EmployeeName(int i, long l) {
        this("kumaran");
		System.out.println("Employee Id : " + i);
		System.out.println("Employee Moblie Number :" + l);

	}

	public EmployeeName(String D, char G) {
		
		this(12,262772688l);
		

		System.out.println("Employee Deparement : " + D);
		System.out.println("Employee Gender:" + G);

	}

	public static void main(String[] arg) {
		EmployeeName te = new EmployeeName("Cloud",'M');

	}

}
