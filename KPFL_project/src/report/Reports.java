package report;

import java.io.FileWriter;
import java.io.IOException;

import object.Fixture;
import object.FootballLeague;
import object.FootballTeam;
import object.Player;
import object.Stadium;
import object.StadiumShop;

public class Reports {
    private FootballLeague league;
	
	public Reports(FootballLeague league) {
	    this.league = league;
	}
	
	public void saveReport(String reportOutput, String fileName) throws IOException {
		FileWriter out = new FileWriter(fileName);
		out.write(reportOutput);
		out.close();
	}
	 
	private String line(char c) {
	    String s = "";
	    for (int i = 0; i < 90; i++) {
	        s = s + c;
	    }
	    return s + "\n";
	}
	
	private String title(String text) {
	    return line('=') + text + "\n" + line('=');
	}
	
	public String fixtureScheduleReport() {
	    String r = title("FIXTURE SCHEDULE AND RESULTS");
	    int count = league.getFixtureCount();
	    if (count == 0) {
	        return r + "No fixtures scheduled yet.\n";
	    }

	    
	    Fixture[] sorted = new Fixture[count];
	    for (int i = 0; i < count; i++) {
	        sorted[i] = league.getFixtures()[i];
	    }
	    for (int pass = 0; pass < count - 1; pass++) {
	        for (int i = 0; i < count - 1 - pass; i++) {
	            String a = sorted[i].getDate() + sorted[i].getTime();
	            String b = sorted[i + 1].getDate() + sorted[i + 1].getTime();
	            if (a.compareTo(b) > 0) {
	                Fixture temp = sorted[i];
	                sorted[i] = sorted[i + 1];
	                sorted[i + 1] = temp;
	            }
	        }
	    }
	    r = r + String.format("%-8s %-10s %-5s %-18s %-18s %-18s %s%n",
	            "ID", "Date", "Time", "Home", "Away", "Stadium", "Status / Score");
	    r = r + line('-');
	    for (int i = 0; i < count; i++) {
	        Fixture f = sorted[i];
	        String outcome = f.getStatus();
	        if (f.isResultRecorded()) {
	            outcome = outcome + "  " + f.getHomeScore() + " - " + f.getAwayScore();
	        }
	        r = r + String.format("%-8s %-10s %-5s %-18s %-18s %-18s %s%n", f.getFixtureId(), f.getDate(),
	                f.getTime(), f.getHomeTeam().getTeamName(), f.getAwayTeam().getTeamName(),
	                f.getStadium().getName(), outcome);
	    }
	    return r;
	}
	
	public String ticketSalesReport() {
	    String r = title("TICKET SALES REPORT");
	    int count = league.getFixtureCount();
	    if (count == 0) {
	        return r + "No fixtures scheduled yet.\n";
	    }
	    r = r + String.format("%-8s %-28s %6s %8s %6s %12s %10s%n",
	            "ID", "Match", "Sold", "Capacity", "Full%", "Total (J$)", "GCT (J$)");
	    r = r + line('-');
	    int totalSold = 0;
	    double totalMoney = 0;
	    double totalGct = 0;
	    for (int i = 0; i < count; i++) {
	        Fixture f = league.getFixtures()[i];
	        double money = 0;
	        double gct = 0;
	        for (int t = 0; t < f.getTicketsSold(); t++) {
	            money = money + f.getTicket(t).getPrice();
	            gct = gct + f.getTicket(t).getGctAmount();
	        }
	        int capacity = f.getStadium().getSeatingCapacity();
	        double percent = capacity > 0 ? (f.getTicketsSold() * 100.0) / capacity : 0.0;
	        String match = f.getHomeTeam().getTeamName() + " v " + f.getAwayTeam().getTeamName();
	        if (match.length() > 28) {
	            match = match.substring(0, 28);
	        }
	        r = r + String.format("%-8s %-28s %6d %8d %5.1f%% %12.2f %10.2f%n", f.getFixtureId(), match,
	                f.getTicketsSold(), capacity, percent, money, gct);
	        totalSold = totalSold + f.getTicketsSold();
	        totalMoney = totalMoney + money;
	        totalGct = totalGct + gct;
	    }
	    r = r + line('-');
	    r = r + String.format("%-8s %-28s %6d %8s %6s %12.2f %10.2f%n", "TOTAL", "", totalSold, "", "", totalMoney, totalGct);
	    return r;
	}
	
	public String shopSalesReport() {
	    String r = title("STADIUM SHOP SALES REPORT");
	    if (league.getStadiumCount() == 0) {
	        return r + "No stadiums registered yet.\n";
	    }
	    double grandTotal = 0;
	    for (int i = 0; i < league.getStadiumCount(); i++) {
	        Stadium s = league.getStadiums()[i];
	        StadiumShop shop = s.getShop();
	        double gct = 0;
	        for (int t = 0; t < shop.getTransactionCount(); t++) {
	            gct = gct + shop.getTransaction(t).getGctAmount();
	        }
	        r = r + String.format("%-26s sales: %3d   GCT: J$%10.2f   total: J$%12.2f%n", s.getName(),
	                shop.getTransactionCount(), gct, shop.getTotalSales());
	        grandTotal = grandTotal + shop.getTotalSales();
	    }
	    r = r + line('-');
	    r = r + String.format("%-26s %35s J$%12.2f%n", "ALL SHOPS", "", grandTotal);
	    return r;
	}

	public String topScorersReport() {
	    String r = title("TOP SCORERS");
	    
	    int totalPlayers = 0;
	    for (int t = 0; t < league.getTeamCount(); t++) {
	        totalPlayers += league.getTeams()[t].getTeamSize();
	    }
	    Player[] scorers = new Player[totalPlayers];
	    String[] teamNames = new String[totalPlayers];
	    int count = 0;
	    for (int t = 0; t < league.getTeamCount(); t++) {
	        FootballTeam team = league.getTeams()[t];
	        for (int p = 0; p < team.getTeamSize(); p++) {
	            if (team.getPlayer(p).getGoals() > 0) {
	                scorers[count] = team.getPlayer(p);
	                teamNames[count] = team.getTeamName();
	                count++;
	            }
	        }
	    }
	    if (count == 0) {
	        return r + "No goals recorded yet.\n";
	    }
	    for (int i = 1; i < count; i++) {
	        Player currentPlayer = scorers[i];
	        String currentName = teamNames[i];
	        int j = i - 1;

	        while (j >= 0 && scorers[j].getGoals() < currentPlayer.getGoals()) {
	            scorers[j + 1] = scorers[j];
	            teamNames[j + 1] = teamNames[j];
	            j--;
	        }

	        scorers[j + 1] = currentPlayer;
	        teamNames[j + 1] = currentName;
	    }
	    
	    r = r + String.format("%-5s %-26s %-22s %5s%n", "Rank", "Player", "Team", "Goals");
	    r = r + line('-');
	    for (int i = 0; i < count; i++) {
	        r = r + String.format("%-5d %-26s %-22s %5d%n", (i + 1), scorers[i].getName(), teamNames[i], scorers[i].getGoals());
	    }
	    return r;
	}
	
	public String fullReport() {
	    return fixtureScheduleReport() + "\n" + ticketSalesReport() + "\n"
	            + shopSalesReport() + "\n" + topScorersReport();
	}

}
