package test;

import io.FileManager;
import java.io.IOException;

import object.FootballTeam;
import object.Player;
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
			
			//FileManager manage = new FileManager("src/test/data");
			FileManager manage2 = new FileManager("src/test/data");
			//manage.saveTeams(teams, 2);
			System.out.println(Arrays.toString(manage2.loadTeams()));
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
