package com.languageFundamentals.methods;
import java.util.Scanner;
public class StudentResult {
	void displayStudent(String name) {
		System.out.println("Entetr your name: "+name);
		
	}
	void CalculateTotal(int m1,int m2, int m3){
		int total= m1+m2+m3;
		System.out.println("calculate total:"+total);
	}
	void calculateavrg(int m1,int m2,int m3) {
		int avg=(m1+m2+m3)/3;
		System.out.println("Calculate Average:"+avg);
	}
	

	void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name");
		String name=sc.next();
		System.out.println("enter marks 1");
		int m1=sc.nextInt();
		System.out.println("enter marks 2");
		int m2=sc.nextInt();
		System.out.println("enter marks 3");
		int m3=sc.nextInt();
		
		
		displayStudent(name);
		CalculateTotal(m1,m2,m3);
		 calculateavrg(m1,m2,m3);
		
		
		
		
		// TODO Auto-generated method stub

	}

}
