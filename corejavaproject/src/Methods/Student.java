package Methods;
import java.util.Scanner;
public class Student {
	int id;
	String name;
	String course;
 Student(){
	 this(101);
 }
 Student(int id){
	 this(id,"Akshitha");
 }
 Student(int id, String name){
	 this(id,name,"CSM");
	 
 }
 Student(int id,String name,String course){
	 this.id=id;
	 this.name=name;
	 this.course=course;
	
	 
	 
 }

 
	public static void main(String[] args) {
		Student s=new Student();
		s.show();
		// TODO Auto-generated method stub

	}
	void show() {
		System.out.println("***************Student Details**************");
		 System.out.println("Student Id:"+this.id);
		 System.out.println("Student name:"+this.name);
		 System.out.println("Student course:"+this.course);
	}

}
