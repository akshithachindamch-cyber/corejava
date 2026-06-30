package com.javaprojects;

public class CricketPlayer {
	static String teamname ="India";
	String playername;
	int runs;
//void disp(){
//	system.out.println("TeamName : +teamname);
	////	system.out.println("PlayerName : +playername);
	/// //	system.out.println("Runs:+runs");
	/// }
	public static void main(String[] args) {
		CricketPlayer c=new CricketPlayer();
		c.playername="virat";
		c.runs=13800;
		System.out.println("Teamname : " +teamname);
		System.out.println("Player name is : " +c.playername);
		System.out.println("Player runs is : " +c.runs);
		//c.disp();

		String teamname ="SA";
		CricketPlayer b=new CricketPlayer();
		b.playername="rohith";
		b.runs= 100;
		System.out.println("Teamname : " +teamname);
		System.out.println("Player name is : " +b.playername);
		System.out.println("Player runs is : " +b.runs);
		//b.disp();

		
		
		
		
		// TODO Auto-generated method stub

	}

}
