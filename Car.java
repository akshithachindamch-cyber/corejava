package com.javaprojects;

public class Car {
	String Brand;
	String Model;
	int price;
	static String showroomname="TATA";
	void car() {
		 System.out.println(Brand);
	     System.out.println(Model);
	     System.out.println(price);
	     System.out.println(showroomname);
	}
	

	public static void main(String[] args) {
		System.out.println("car Details");
		 Car c=new  Car();
		 c.Brand="mahindra";
		 c.Model="sport";
	     c.price=1000000;
	     c.car();
	     Car c1=new  Car();
	     c1.Brand="kia";
		 c1.Model="jeep";
	     c1.price=1100000;
	     String showroomname="hundai";
	     System.out.println(c1.Brand);
	     System.out.println(c1.Model);
	     System.out.println(c1.price);
	     System.out.println(showroomname);
	     
		// TODO Auto-generated method stub

	}

}
