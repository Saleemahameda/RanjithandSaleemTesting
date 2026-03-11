package com.keywords_concepts;

public class ThisnandSuperMethod  extends ThisandSuper{

	
	public void superMethod() {
		
		System.out.println(this.a);
		
	}
	
	
	public static void main(String[] args) {
		ThisnandSuperMethod superandthis = new ThisnandSuperMethod();		
		superandthis.superMethod();
		superandthis.thismehod();
	}
}
