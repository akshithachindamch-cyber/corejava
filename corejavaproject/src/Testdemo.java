
public class Testdemo {

	void main(String[] args) {
	showplandetails();
    recharge(299.0);
	}
	void showplandetails() {
		String planname="Unlimited 299";
		String Validity="28 days";
		String Data="1.5GB/Day";
		String calls="Unlimited";
	System.out.println("Current Recharge Plan");
	System.out.println("Plan Name:" +planname);
	System.out.println("Validity:" +Validity);
	System.out.println("Data :" +Data);
	System.out.println("Calls:" +calls);
	
		
	}
	void recharge(double amt) {
		System.out.println("Recharge Successful");
		System.out.println("Recharge Amount:" +amt);
		
	}

}
