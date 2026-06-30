package com.javaprojects;

public class Employeee {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("garbage collected");
	}

	public static void main(String[] args) {
		Employeee emp=new Employeee();
		System.out.println(emp);
		System.out.println(emp.hashCode());
		emp=null;
		System.gc();
		System.out.println("object is elgible for garbage collection");
		
		// TODO Auto-generated method stub\
		Employeee e=new Employeee();
		System.out.println(e);
		System.out.println(e.hashCode());
	

	}

}
