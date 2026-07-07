package com.languageFundamentals;

public class Test {
	int id=101;
	String name="Akshitha";
	void method1() {
		System.out.println("method calling");
	}
	

	public static void main(String[] args) {
		System.out.println("Main method started");
		Test t=new Test();
		System.out.println("Id : "+t.id);
		System.out.println("Name : " +t.name);
	    t.method1();
		System.out.println("Main method ended");
		
		// TODO Auto-generated method stub

	}

}
