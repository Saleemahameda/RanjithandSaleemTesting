package com.abstraction_topics;

public class Comp implements RedBus, MakeMyTrip {

	public void vehicelType() {

		System.out.println("A/C Seater");
	}

	public void place() {
		
		System.out.println("Trichy");

	}

	public void Amount() {
		
		System.out.println(1200);

	}

	public static void main(String[] args) {
		Comp  ite = new Comp();
		ite.vehicelType();
		ite.place();
		ite.Amount();
	}
	
}
