package ui;

import java.io.IOException;
import java.util.Scanner;
import io.FileManager;
import object.FootballTeam;
import object.MatchOfficial;
import object.Spectator;
import object.Stadium;
import report.Reports;

public class MainMenu {
	private static final int MAX_SPECTATORS = 200;
	private FileManager fileManager;
	private Reports reports;
	private Scanner scanner = new Scanner(System.in);
	

    public MainMenu() {
        fileManager = new FileManager("src/test/data");
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
            MainMenu menu = new MainMenu();
            menu.allMenu();
        } catch (Exception e) {
            System.out.println("Could not start the system: " + e.getMessage());
        }

	}
	
	public void allMenu() {
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n===== KPFL MATCH DAY MANAGEMENT SYSTEM =====");
            System.out.println("1. Teams, players and coaches");
            System.out.println("2. Stadiums and match officials");
            System.out.println("3. Fixtures and results");
            System.out.println("4. Spectators and tickets");
            System.out.println("5. Stadium shop");
            System.out.println("6. Reports");
            System.out.println("7. Save all data");
            System.out.println("8. Load all data");
            System.out.println("0. Exit");
            System.out.print("Select Option: ");
            choice = scanner.nextInt();
            
            if (choice == 1 ) teamMenu();
            else if (choice == 2) stadiumMenu();
            else if (choice == 3) fixtureMenu();
            else if (choice == 4) ticketMenu();
            else if (choice == 5) shopMenu();
            else if (choice == 6) reportMenu();
            else if (choice == 7) saveAll();
            else if (choice == 8) loadAll();
            else if (choice != 0) System.out.println("Invalid Input");
            
		}
		 System.out.println("Exited Program!");
	}
	private void teamMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- TEAMS ---");
            System.out.println("1.  Register team        2. Approve team        3. Suspend team");
            System.out.println("4.  Add player           5. Remove player       6. Add coach");
            System.out.println("7.  Remove coach         8. List teams          9. Search team");
            System.out.println("10. Show team squad      0. Back");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            try { 
            	if(choice == 1) {
            		
            	}
            	
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
	
	private void stadiumMenu() {
		int choice = -1;
		while (choice != 0) {
			System.out.println("\n--- STADIUMS AND OFFICIALS ---");
            System.out.println("1. Register stadium     2. List stadiums       3. Change field condition");
            System.out.println("4. Register official    5. List officials      0. Back");
            choice = scanner.nextInt();
            try {
                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void fixtureMenu() {
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n--- FIXTURES ---");
            System.out.println("1. Create fixture       2. List fixtures               3. Assign official");
            System.out.println("4. Record result        5. Inspect match preparation   0. Back");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            try {
            	
            }catch(Exception e) {
            	System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void recordResults() throws Exception{
		
	}
	
	private void ticketMenu() {
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n--- SPECTATORS AND TICKETS ---");
            System.out.println("1. Register spectator   2. Sell ticket   3. Seats left for a fixture   0. Back");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            try {
            	
            }catch (Exception e) {
            	System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void shopMenu() {
		int choice = -1;
		while (choice != 0) {
			System.out.println("\n--- SHOP at  Stadium name  ---");
            System.out.println("1. Add merchandise      2. Add food/drink      3. List products");
            System.out.println("4. Restock              5. Remove product      6. Make a sale");
            System.out.println("7. Save inventory                              8. Load inventory from file");
            System.out.println("9. View one record from the file (by position) 0. Back");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            try {
            	if(choice == 1) {
            		
            	}
            }catch (Exception e) {
            	System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void makeSale() throws Exception{
		
	}
	private void storeInventory(String fileName) throws Exception {
		
	}
	
    private void retrieveInventory( String fileName) throws Exception {
    	
    }
    
    private void reportMenu() {
    	int choice = -1;
    	while (choice != 0) {
    		 System.out.println("\n--- REPORTS ---");
             System.out.println("1. League standings     2. Fixture schedule    3. Ticket sales");
             System.out.println("4. Shop sales           5. Top scorers         6. Save all reports to a file");
             System.out.println("0. Back");
             System.out.print("Select option: ");
             choice = scanner.nextInt();
             try {
            	            	 
             }catch (Exception e) {
                 System.out.println("Error: " + e.getMessage());
             }
    	}
    }
    
    private void saveAll() {
       /* try {
            
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }*/
    }
    
	private void loadAll() {
	    try {
	        //FootballLeague fresh = new FootballLeague(league.getLeagueName(), league.getSeason(), league.getCommissioner());
	
	        FootballTeam[] teams = fileManager.loadTeams();
	        for (int i = 0; i < teams.length; i++) fresh.registerTeam(teams[i]);
	        fileManager.loadPlayers(teams);
	        fileManager.loadCoaches(teams);
	
	        Stadium[] stadiums = fileManager.loadStadiums();
	        for (int i = 0; i < stadiums.length; i++) fresh.registerStadium(stadiums[i]);
	
	        MatchOfficial[] officials = fileManager.loadOfficials();
	        for (int i = 0; i < officials.length; i++) fresh.registerOfficial(officials[i]);
	
	        Spectator[] loadedSpectators = fileManager.loadSpectators();
	        Spectator[] newSpectators = new Spectator[MAX_SPECTATORS];
	        for (int i = 0; i < loadedSpectators.length && i < MAX_SPECTATORS; i++) newSpectators[i] = loadedSpectators[i];
	
	        Fixture[] fixtures = fileManager.loadFixtures(teams, stadiums, officials);
	        for (int i = 0; i < fixtures.length; i++) fresh.addLoadedFixture(fixtures[i]);
	        fileManager.loadTickets(fixtures, loadedSpectators);
	
	        //league = fresh;                                  // everything loaded OK - switch over
	        spectators = newSpectators;
	        spectatorCount = Math.min(loadedSpectators.length, MAX_SPECTATORS);
	        reports = new ReportGenerator(league);
	        System.out.println("Loaded " + teams.length + " teams, " + stadiums.length + " stadiums, "
	                + officials.length + " officials, " + fixtures.length + " fixtures.");
	    } catch (Exception e) {
	        System.out.println("Could not load: " + e.getMessage());
	    }
	}
	
	

}
