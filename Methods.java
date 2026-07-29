	package com.javaprojects;

public class Methods {
	

	public static void main(String[] args) {
		System.out.println("main method started");
		 Methods m=new Methods();
		 hello();
		 m.hello1();
		 
	}
		 static void hello() {
			 System.out.println("hello");
		 }
		 void hello1() {
			 hello2();
			 System.out.println("hello1");
			 
		 }
		 void hello2() {
			 hello3();
			 hello5();
			 System.out.println("hello2");
		 }
		 static void hello3() {
			 hello4();
			 System.out.println("hello3");
		 }
		 static void hello4() {
			 Methods m2=new Methods();
			 System.out.println("hello4");
		 }
		 void hello5() {
			 Methods m3=new Methods();
			 System.out.println("hello5");
		 }
		// TODO Auto-generated method stub

	}

