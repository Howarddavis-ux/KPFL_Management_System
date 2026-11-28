package io;

import object.Coach;
import object.Fixture;
import object.FootballTeam;
import object.MatchOfficial;
import object.Player;
import object.Spectator;
import object.Stadium;
import object.Ticket;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class FileManager {
	private String directory;
	
	public FileManager(String directory) {
		this.directory = directory;
		new File(directory).mkdirs();
	}
	
	public String path(String fileName) {
		return directory + File.separator + fileName;
	}
	
	public void storeLines(String fileName, String[] lines, int count) throws IOException {
		FileWriter outFile = new FileWriter(path(fileName));
		for(int i = 0; i < count; i++) {
			outFile.write(lines[i] + "\n");
		}
		outFile.close();
	}
	
	public void storeLine(String fileName, String line) throws IOException {
		FileWriter outFile = new FileWriter(path(fileName));
		outFile.write(line + "\n");
		outFile.close();
	}
	
	public String[] retrieveAllLines(String fileName) throws IOException {
		File file = new File(path(fileName));
		if (!file.exists()) {
            return new String[0];
        }
		
		int count = 0;
		Scanner in = new Scanner(file);
		while(in.hasNextLine()) {
			String line = in.nextLine();
			
			if(!line.trim().equals("")) {
				count++;
			}
		}
		in.close();
		
		String[] lines = new String[count];
		int index = 0;
		in = new Scanner(file);
		while(in.hasNextLine()) {
			String line = in.nextLine();
			
			if(!line.trim().equals("")) {
				lines[index] = line.trim();
                index++;
			}
		}
		in.close();
		return lines;
	}
	
	//Team
	public void saveTeams(FootballTeam[] teams, int count) throws IOException {
	    String[] lines = new String[count];
	    for (int i = 0; i < count; i++) lines[i] = teams[i].toFileString();
	    storeLines("teams.txt", lines, count);
	}
	
	public FootballTeam[] loadTeams() throws IOException {
	    String[] lines = retrieveAllLines("teams.txt");
	    FootballTeam[] teams = new FootballTeam[lines.length];
	    for (int i = 0; i < lines.length; i++) {
	        try {
	            String[] f = lines[i].split(",");
	            teams[i] = new FootballTeam(f[0], f[1], f[2], Integer.parseInt(f[3]), f[4]);
	        } catch (Exception e) {
	            throw new IOException("Bad line in teams.txt: " + lines[i], e);
	        }
	    }
	    return teams;
	}
	
	//Player
	public void savePlayers(FootballTeam[] teams, int teamCount) throws IOException {
	    int total = 0;
	    for (int t = 0; t < teamCount; t++) total += teams[t].getPlayers().size();

	    String[] lines = new String[total];
	    int index = 0;
	    for (int t = 0; t < teamCount; t++) {
	        for (int p = 0; p < teams[t].getPlayers().size(); p++) {
	            lines[index++] = teams[t].getRegistrationNumber() + "," + teams[t].getPlayer(p).toFileString();
	        }
	    }
	    storeLines("players.txt", lines, total);
	}
	
	public void loadPlayers(FootballTeam[] teams) throws IOException {
	    String[] lines = retrieveAllLines("players.txt");
	    for (int i = 0; i < lines.length; i++) {
	        try {
	            String[] f = lines[i].split(",");
	            FootballTeam team = findTeam(teams, f[0]);
	            team.addPlayer(new Player(f[1], f[2], Integer.parseInt(f[3]), f[4],
	                    f[5], Integer.parseInt(f[6]), Integer.parseInt(f[7]), f[8]));
	        } catch (Exception e) {
	            throw new IOException("Bad line in players.txt: " + lines[i] + " (" + e.getMessage() + ")", e);
	        }
	    }
	}
		
	//Coaches
	public void saveCoaches(FootballTeam[] teams, int teamCount) throws IOException {
	    int total = 0;
	    for (int t = 0; t < teamCount; t++) total += teams[t].getCoaches().size();

	    String[] lines = new String[total];
	    int index = 0;
	    for (int t = 0; t < teamCount; t++) {
	        for (int c = 0; c < teams[t].getCoaches().size(); c++) {
	            lines[index++] = teams[t].getRegistrationNumber() + "," + teams[t].getCoach(c).toFileString();
	        }
	    }
	    storeLines("coaches.txt", lines, total);
	}
	
	public void loadCoaches(FootballTeam[] teams) throws IOException {
	        String[] lines = retrieveAllLines("coaches.txt");
	    for (int i = 0; i < lines.length; i++) {
	        try {
	            String[] f = lines[i].split(",");
	            FootballTeam team = findTeam(teams, f[0]);
	            // Coach(String id, String name, int age, String gender, String qualification, String coachingRole, String teamAssignment)
	            team.addCoach(new Coach(f[1], f[2], Integer.parseInt(f[3]), f[4], f[5], f[6], f[7]));
	        } catch (Exception e) {
	            throw new IOException("Bad line in coaches.txt: " + lines[i]);
	        }
	    }
	}
	
	//Stadiums
	public void saveStadiums(Stadium[] stadiums, int count) throws IOException {
	        String[] lines = new String[count];
	        for (int i = 0; i < count; i++) {
	            lines[i] = stadiums[i].toFileString();
	        }
	        storeLines("stadiums.txt", lines, count);
	}
	
	public Stadium[] loadStadiums() throws IOException {
	    String[] lines = retrieveAllLines("stadiums.txt");
	    Stadium[] stadiums = new Stadium[lines.length];
	    for (int i = 0; i < lines.length; i++) {
	        try {
	            String[] f = lines[i].split(",");
	            stadiums[i] = new Stadium(f[0], f[1], f[2], Integer.parseInt(f[3]), f[4], Double.parseDouble(f[5]));
	        } catch (Exception e) {
	            throw new IOException("Bad line in stadiums.txt: " + lines[i]);
	        }
	    }
	    return stadiums;
	}
	
	//Match Officials
	public void saveOfficials(MatchOfficial[] officials, int count) throws IOException {
	    String[] lines = new String[count];
	    for (int i = 0; i < count; i++) {
	        lines[i] = officials[i].toFileString();
	    }
	    storeLines("officials.txt", lines, count);
	}
	
	public MatchOfficial[] loadOfficials() throws IOException {
	    String[] lines = retrieveAllLines("officials.txt");
	    MatchOfficial[] officials = new MatchOfficial[lines.length];
	    for (int i = 0; i < lines.length; i++) {
	        try {
	            String[] f = lines[i].split(",");
	            //MatchOfficial(String id, String name, int age, String gender, String officiatingRole, String rank, boolean available)
	            officials[i] = new MatchOfficial(f[0], f[1], Integer.parseInt(f[2]), f[3], f[4],f[5],Boolean.parseBoolean(f[6]));
	        } catch (Exception e) {
	            throw new IOException("Bad line in officials.txt: " + lines[i]);
	        }
	    }
	    return officials;
	}
	
    // Spectators
	public void saveSpectators(Spectator[] spectators, int count) throws IOException {
        String[] lines = new String[count];
        for (int i = 0; i < count; i++) {
            lines[i] = spectators[i].toFileString();
        }
        storeLines("spectators.txt", lines, count);
    }

    public Spectator[] loadSpectators() throws IOException {
        String[] lines = retrieveAllLines("spectators.txt");
        Spectator[] spectators = new Spectator[lines.length];
        for (int i = 0; i < lines.length; i++) {
            try {
                String[] f = lines[i].split(",");
                spectators[i] = new Spectator(f[0], f[1], Integer.parseInt(f[2]), f[3], f[4]);
            } catch (Exception e) {
                throw new IOException("Bad line in spectators.txt: " + lines[i]);
            }
        }
        return spectators;
    }
    
    //Fixtures
    public void saveFixtures(Fixture[] fixtures, int count) throws IOException {
        String[] lines = new String[count];
        for (int i = 0; i < count; i++) {
            lines[i] = fixtures[i].toFileString();
        }
        storeLines("fixtures.txt", lines, count);
    }

    public Fixture[] loadFixtures(FootballTeam[] teams, Stadium[] stadiums, MatchOfficial[] officials)
            throws IOException {
        String[] lines = retrieveAllLines("fixtures.txt");
        Fixture[] fixtures = new Fixture[lines.length];
        for (int i = 0; i < lines.length; i++) {
            try {
                String[] f = lines[i].split(",");
                FootballTeam home = findTeam(teams, f[1]);
                FootballTeam away = findTeam(teams, f[2]);
                Stadium stadium = null;
                for (int s = 0; s < stadiums.length; s++) {
                    if (stadiums[s].getStadiumId().equalsIgnoreCase(f[3])) {
                        stadium = stadiums[s];
                    }
                }
                if (stadium == null) {
                    throw new IOException("Unknown stadium " + f[3]);
                }
                fixtures[i] = new Fixture(f[0], home, away, stadium, f[4], f[5]);
                fixtures[i].restore(f[6], Integer.parseInt(f[7]), Integer.parseInt(f[8]), Boolean.parseBoolean(f[9]));
                if (!f[10].equals("-")) {
                    String[] ids = f[10].split(";");
                    for (int k = 0; k < ids.length; k++) {
                        for (int o = 0; o < officials.length; o++) {
                            if (officials[o].getId().equalsIgnoreCase(ids[k])) {
                                fixtures[i].assignOfficial(officials[o]);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                throw new IOException("Bad line in fixtures.txt: " + lines[i]);
            }
        }
        return fixtures;
    }
    
    //Tickets
    public void saveTickets(Fixture[] fixtures, int fixtureCount) throws IOException {
        int total = 0;
        for (int f = 0; f < fixtureCount; f++) {
            total = total + fixtures[f].getTicketsSold();
        }
        String[] lines = new String[total];
        int index = 0;
        for (int f = 0; f < fixtureCount; f++) {
            for (int t = 0; t < fixtures[f].getTicketsSold(); t++) {
                lines[index] = fixtures[f].getTicket(t).toFileString();
                index++;
            }
        }
        storeLines("tickets.txt", lines, total);
    }

    public void loadTickets(Fixture[] fixtures, Spectator[] spectators) throws IOException {
        String[] lines = retrieveAllLines("tickets.txt");
        for (int i = 0; i < lines.length; i++) {
            try {
                String[] f = lines[i].split(",", -1);
                Fixture fixture = null;
                for (int x = 0; x < fixtures.length; x++) {
                    if (fixtures[x].getFixtureId().equalsIgnoreCase(f[1])) {
                        fixture = fixtures[x];
                    }
                }
                if (fixture == null) {
                    throw new IOException("Unknown fixture " + f[1]);
                }
                Spectator holder = null;
                if (!f[4].isEmpty()) {
                    for (int s = 0; s < spectators.length; s++) {
                        if (spectators[s].getId().equalsIgnoreCase(f[4])) {
                            holder = spectators[s];
                        }
                    }
                }
                fixture.restoreTicket(new Ticket(f[0], f[1], Integer.parseInt(f[2]), Double.parseDouble(f[3]), holder));
            } catch (Exception e) {
                throw new IOException("Bad line in tickets.txt: " + lines[i]);
            }
        }
    }
	
    private FootballTeam findTeam(FootballTeam[] teams, String regNo) throws IOException {
        for (FootballTeam t : teams)
            if (t.getRegistrationNumber().equalsIgnoreCase(regNo.trim())) return t;
        throw new IOException("Unknown team " + regNo);
    }
}
