package Methods;

public class Copyconstructor {
	String moviename;
	String producer;
	String Director;
	double budget;
	Copyconstructor(){
		System.out.println("No arg constructor called");
	}
	Copyconstructor(String moviename,String producer){
		this.moviename=moviename;
		this.producer=producer;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
