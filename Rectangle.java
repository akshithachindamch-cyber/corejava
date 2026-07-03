package com.javaprojects;

public class Rectangle {
	int l=3;
	int b=4;
	int Area=l*b;
	int p=2*l*b;
	void calculateArea() {
		System.out.println("Area of rectangle:" +Area);
		System.out.println("perimeter of rectangle:" +p);
		
	}

	public static void main(String[] args) {
		Rectangle r=new Rectangle();
	    r.calculateArea();
		
		// TODO Auto-generated method stub

	}

}
