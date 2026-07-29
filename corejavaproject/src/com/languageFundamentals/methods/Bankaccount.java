package com.languageFundamentals.methods;

public class Bankaccount {

	public static void main(String[] args) {
		System.out.println("Details of bankAccount");
		Bankaccount b=new Bankaccount();
		b.displayaccount();
		
		
	}
	void displayaccount() {
		long Ano=139999928191L;
		String Aholdername="Akshitha";
		String Atype="savings";
		Double balance=35000.00;
		System.out.println("Account number:"+Ano);
		System.out.println("Account Holdername:"+Aholdername);
		System.out.println("Account type:"+Atype);
		System.out.println("Account balance:"+balance);
	}

}
