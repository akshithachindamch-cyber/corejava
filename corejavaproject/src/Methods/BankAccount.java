package Methods;

public class BankAccount {
	String Accountholder;
	long AccountNo;
	double balance;
	 BankAccount(){
		 this("unknown");
	 }
	 BankAccount(String Accountholder){
		 this(Accountholder,0);
	 }
	 BankAccount(String Accountholder,long AccountNo){
		 this(Accountholder,AccountNo,0.0);
	 }
	 BankAccount(String Accountholder,long AccountNo,double balance){
		 this.Accountholder=Accountholder;
		 this.AccountNo=AccountNo;
		 this.balance=balance;
	 }
	 void display() {
		 System.out.println("Account Holder:"+Accountholder);
		 System.out.println("Account Number:"+AccountNo);
		 System.out.println("Balance:"+balance);
	 }

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		BankAccount b1=new BankAccount("Krishna");
		BankAccount b2=new BankAccount("Krishna",1234567890);
		BankAccount b3=new BankAccount("Krishna",1234567890,50000.0);
		b.display();
		b1.display();
		b2.display();
		b3.display();
		// TODO Auto-generated method stub

	}

}
