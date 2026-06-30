package com.javaprojects;

public class Bestfriends {
    int jerNo;
    String name;
    static int id;
    static String place;

    public static void main(String[] args) {
        System.out.println("main method started");

        Bestfriends friend = new Bestfriends();

        System.out.println("object1 info");

        friend.jerNo = 101;
        friend.name = "Sony";
        friend.id = 102;
        friend.place = "Mancherial";
        

        System.out.println(friend.jerNo);
        System.out.println(friend.name);
        System.out.println(friend.id);
        System.out.println(friend.place);
        
        Bestfriends student = new Bestfriends();
        System.out.println("object2 info");
        student.jerNo = 103;
        student.name = "mony";
        System.out.println(student.jerNo);
        System.out.println(student.name);
        System.out.println(student.id);
        System.out.println(student.place);
        
        Bestfriends employee = new Bestfriends();
        System.out.println("object3 info");
        employee.jerNo = 105;
        employee.name = "chinnu";
        employee.id = 106;
        employee.place = "Hyd";
        System.out.println(employee.jerNo);
        System.out.println(employee.name);
        System.out.println(employee.id);
        System.out.println(employee.place);

    }
}








//package com.javaprojects;
//
//public class CricketPlayer {
//
//    // Static variable (shared by all objects)
//    static String teamName = "India";
//
//    // Instance variables (separate for each object)
//    String playerName;
//    int runs;
//
//    public static void main(String[] args) {
//
//        // Creating first object
//        CricketPlayer player1 = new CricketPlayer();
//        player1.playerName = "Virat Kohli";
//        player1.runs = 13800;
//
//        // Creating second object
//        CricketPlayer player2 = new CricketPlayer();
//        player2.playerName = "Rohit Sharma";
//        player2.runs = 11000;
//
//        // Displaying Player 1 details
//        System.out.println("Player 1 Details");
//        System.out.println("Team Name : " + CricketPlayer.teamName);
//        System.out.println("Player Name : " + player1.playerName);
//        System.out.println("Runs : " + player1.runs);
//
//        System.out.println();
//
//        // Displaying Player 2 details
//        System.out.println("Player 2 Details");
//        System.out.println("Team Name : " + CricketPlayer.teamName);
//        System.out.println("Player Name : " + player2.playerName);
//        System.out.println("Runs : " + player2.runs);
//
//        System.out.println();
//
//        // Showing static variable is shared
//        CricketPlayer.teamName = "Team India";
//
//        System.out.println("After changing static variable:");
//        System.out.println("Player 1 Team : " + player1.teamName);
//        System.out.println("Player 2 Team : " + player2.teamName);
//    }
//}