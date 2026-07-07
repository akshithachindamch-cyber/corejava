package com.languageFundamentals;

public class Employeedata {
	int EmployeeId=101;
	char EmployeeGrade='A';
	double Salary=30000.00;
	boolean isPermanentEmployeeStatus=true;
	String experience= "1 year";
	short workingdays=5;
	long phnNo= 9550228732L;
	double BonusAmount=5000.00;

	public static void main(String[] args) {
		Employeedata e=new Employeedata();
		System.out.println("Employee Id          :"+e.EmployeeId);
		System.out.println("Employee Grade       :"+e.EmployeeGrade);
		System.out.println("Employee Salary      :"+e.Salary);
		System.out.println("Employee Status      :"+e.isPermanentEmployeeStatus);
		System.out.println("Employee experience  :"+e.experience);
		System.out.println("Employee working days:"+e.workingdays);
		System.out.println("Employee PhoneNo     :"+e.phnNo);
		System.out.println("Employee BonusAmount :"+e.BonusAmount);




		// TODO Auto-generated method stub

	}

}
