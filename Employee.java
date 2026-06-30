package com.javaprojects;

public class Employee {
	static String companyname;
	static String location;
	String employeename;
	int salary;
	static {
		companyname="Google";
		location="HYD";
	}
	void display() {
		
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("company name: "+companyname);
		System.out.println("Location: "+location);
		// TODO Auto-generated method stub
		Employee e=new Employee();
		Employee e1=new Employee();
		e.employeename="Akshitha";
		e.salary=10000;
		e1.employeename="Akshith";
		e1.salary=20000;
		System.out.println(e.employeename);
		System.out.println(e.salary);
		System.out.println(e1.employeename);
		System.out.println(e1.salary);
        e.display();
        e1.display();
	}

}
