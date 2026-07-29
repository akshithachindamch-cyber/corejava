package Methods;
import java.util.Scanner;
public class Cricketplayer {
	String playername;
	int Matchesplayed;
	int totalruns;
	Cricketplayer(String playername,int Matchesplayed,int totalruns){
		this.playername=playername;
		this.Matchesplayed=Matchesplayed;
		this.totalruns=totalruns;
	}
	void avg() {
		int Avgruns=totalruns/Matchesplayed;
		System.out.println("Playername:"+playername);
		System.out.println("Matchesplayed:"+Matchesplayed);
		System.out.println("Totalruns:"+totalruns);
		System.out.println("Avgruns:"+Avgruns);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the player name");
		String playername=sc.nextLine(); 
		System.out.println("Matchesplayed");
		int Matchesplayed=sc.nextInt();
		System.out.println("Total runs");
		int totalruns=sc.nextInt();
		Cricketplayer c=new Cricketplayer(playername,Matchesplayed,totalruns);
		c.avg();
	
		
		// TODO Auto-generated method stub

	}

}
