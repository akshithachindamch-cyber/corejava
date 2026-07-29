package Methods;
import java.util.Scanner;
public class Patient {
	String patientname;
	int age;
	int roomchargeperday;
	int daysadmitted;
	Patient(String patientname,int age,int roomchargeperday,int daysadmitted){
		this.patientname=patientname;
		this.age=age;
		this.roomchargeperday=roomchargeperday;
		this.daysadmitted=daysadmitted;
	}
	void show() {
		int total=roomchargeperday*daysadmitted;
		System.out.println("Patient Name:"+patientname);
		System.out.println("Age:"+age);
		System.out.println("Room charge per day:"+roomchargeperday);
		System.out.println("No.ofdaysadmitted:"+daysadmitted);
		System.out.println("Total Hospital bill:"+total);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the patient Name");
		String patientname=sc.nextLine();
		System.out.println("Enter the patient Age");
		
		int age=sc.nextInt();
		System.out.println("Room Charge per day");
		int roomchargeperday=sc.nextInt();
		System.out.println("No.of days Admitted");
		int daysadmitted=sc.nextInt();
		
		Patient p=new Patient(patientname,age,roomchargeperday,daysadmitted);
		p.show();
		
		// TODO Auto-generated method stub

	}

}
