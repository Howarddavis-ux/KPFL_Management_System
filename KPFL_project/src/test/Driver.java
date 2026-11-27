package test;

import io.FileManager;
import java.io.IOException;

import object.FootballTeam;
import object.Player;
import object.Stadium;
import object.Ticket;

import io.FileManager;
import java.util.Arrays;

public class Driver {

	public static void main(String[] args) {
		try {
			Player[] players = {
			    new Player("101", "Andre Blake", 25, "Male", "Goalkeeper", 1, 0, "Active"),
			    new Player("102", "Khadija Shaw", 23, "Female", "Forward", 9, 18, "Active"),
			    new Player("103", "Damion Lowe", 28, "Male", "Defender", 5, 3, "Active"),
			    new Player("104", "Traci-Ann Campbell", 16, "Female", "Midfielder", 8, 2, "Active")
			};

			FootballTeam team1 = new FootballTeam("Portmore United FC", "St. Catherine", "001", 22, "Registered");
			team1.addPlayer(players[0]);
			team1.addPlayer(players[2]);

			FootballTeam team2 = new FootballTeam("Kingston Strikers SC", "Kingston", "002", 18, "Unregistered");
			team2.addPlayer(players[1]);
			team2.addPlayer(players[3]);

			FootballTeam[] teams = { team1, team2 };
			
			FileManager manage = new FileManager("src/test/data");
			FileManager manage2 = new FileManager("src/test/data");
			//manage.saveTeams(teams, 2);
			FootballTeam[] teamsTest = manage2.loadTeams();
			System.out.println(teamsTest[0].toString());
			
			Stadium[] stadiums = {
			    new Stadium("STD-01", "National Stadium", "Kingston", 35000, "Good", 1500.00),
			    new Stadium("STD-02", "Sabina Park", "Kingston", 20000, "Fair", 1200.00),
			    new Stadium("STD-03", "Jarrett Park", "Montego Bay", 8000, "Good", 1000.00),
			    new Stadium("STD-04", "Trelawny Stadium", "Falmouth", 25000, "Excellent", 2000.00)
			};
			
			manage.saveStadiums(stadiums, 4);
			Stadium[] stadTest = manage2.loadStadiums();
			System.out.println(stadTest[0].toFileString());
			
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
