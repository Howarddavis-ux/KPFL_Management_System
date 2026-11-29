package ui;

import java.io.IOException;
import java.util.Scanner;
import exceptions.InvalidDataException;
import exceptions.LeagueValidationException;
import io.FileManager;
import io.InventoryManager;
import object.FootballTeam;
import object.LeagueCommissioner;
import object.MatchOfficial;
import object.Merchandise;
import object.Product;
import object.SaleTransaction;
import object.Player;
import object.Spectator;
import object.Stadium;
import object.StadiumShop;
import object.Ticket;
import object.Coach;
import object.Fixture;
import object.FoodItem;
import object.FootballLeague;
import report.Reports;

public class MainMenu {
	private static final int MAX_SPECTATORS = 200;
	private FootballLeague league;
	private FileManager fileManager;
	private Reports reports;
    private Spectator[] spectators = new Spectator[MAX_SPECTATORS];
    private int spectatorCount = 0;
	private Scanner scanner = new Scanner(System.in);
	

    public MainMenu() throws InvalidDataException {
        fileManager = new FileManager("src/data");
        LeagueCommissioner commissioner;
		try {
			commissioner = new LeagueCommissioner("COM001", "League Commissioner", 45, "Male", "Commissioner", 0);
	        league = new FootballLeague("Kingston Premier Football League", "2026/27", commissioner);
		} catch (LeagueValidationException e) {
			throw new InvalidDataException("Could not initialize commissioner: " + e.getMessage());
		}

        reports = new Reports(league);
    }

	public static void main(String[] args) {
		try {
            MainMenu menu = new MainMenu();
            menu.loadAll();
            menu.allMenu();
        } catch (Exception e) {
            System.out.println("Could not start the system: " + e.getMessage());
        }
	}
	
	public void allMenu() {
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n===== KPFL MATCH DAY MANAGEMENT SYSTEM =====");
            System.out.println("[1]. Teams, players and coaches");
            System.out.println("[2]. Stadiums and match officials");
            System.out.println("[3]. Fixtures and results");
            System.out.println("[4]. Spectators and tickets");
            System.out.println("[5]. Stadium shop");
            System.out.println("[6]. Reports");
            System.out.println("[7]. Save all data");
            System.out.println("[8]. Load all data");
            System.out.println("[0]. Exit");	
            choice = readInt("Select Option:  ");

            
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
            System.out.println("\n------------------------- TEAMS --------------------------------");
            System.out.println("[1]. Register team        [2]. Suspend team        [3]. Add player");
            System.out.println("[4]. Remove player        [5]. Add coach           [6]. Remove coach");
            System.out.println("[7]. List teams           [8]. Search team         [9]. Show team squad");
            System.out.println("[0]. Back");
            choice = readInt("Select Option:  ");
            try { 
            	if (choice == 1) {
                    FootballTeam t = new FootballTeam(readString("Registration no (e.g FT-000): "), readString("Team name: "), readString("Parish: ")
                    		,readInt("Squad Size: "), readString("Status(e.g Registered/Unregistered/Suspended): "));
                    league.registerTeam(t);                    
                } else if (choice == 2) {
                    league.getCommissioner().suspendTeam(validTeam(readString("Team registration no: ")));
                    System.out.println("Team suspended.");
                    
                } else if (choice == 3) {
                    FootballTeam t = validTeam(readString("Team registration no: ")); 
                    Player p = new Player(readString("Player ID (e.g. FP-000): "), readString("Name: "), readInt("Age: "),
                            readString("Gender: "), readString("Position (GoalKeeper/Defender/Midfielder/Foward): "),
                            readInt("Jersey number: "), readInt("Total Goal: "),  readString("Playing Status(e.g Active/Injured/Suspended): "));
                    t.addPlayer(p);
                    System.out.println("Player added.");
                    
                } else if (choice == 4) {
                    boolean removed = validTeam(readString("Team registration no: ")).removePlayer(readString("Player ID (e.g. FP-000): "));
                    //line 115 works by invoking the removePlayer method of the team that is return by valid team, removePlayer return boolean value
                    System.out.println(removed ? "Player removed." : "Player not found.");
                    
                } else if (choice == 5) {
                    FootballTeam t = validTeam(readString("Team registration no: "));
                    t.addCoach(new Coach(readString("Coach ID (e.g. FC-000): "), readString("Name: "), readInt("Age: "),
                            readString("Gender: "), readString("Qualification: "), readString("Role (e.g.  Head Coach/ Assistant Coach/Goalkeeper Coach): "),
                            readString("Team (e.g Team Reg #): ")));
                    System.out.println("Coach added.");
                    
                } else if (choice == 6) {
                    boolean removed = validTeam(readString("Team registration no: ")).removeCoach(readString("Coach ID (e.g. FC-000): "));
                    //line 126 works by invoking the removeCoach method of the team that is return by valid team, removeCoach return boolean value
                    System.out.println(removed ? "Coach removed." : "Coach not found.");
                    
                } else if (choice == 7) {
                    if (league.getTeamCount() == 0) System.out.println("No teams yet.");
                    String header = "=============================TEAMS LIST===============================";
                    System.out.println(header);
                    for (int i = 0; i < league.getTeamCount(); i++) {
                        System.out.println(league.getTeams()[i].toString());
                    }
                    
                } else if (choice == 8) {
                    FootballTeam t = league.searchTeam(readString("Team name or registration no: "));
                    System.out.println(t == null ? "No team found." : t.toString());
                    
                } else if (choice == 9) {
                    FootballTeam t = validTeam(readString("Team registration no: "));
                    System.out.println("\n" + t);
                    String borderP = "+------+--------------------+-----+--------+------------+---------+-------+----------------+";
                    System.out.println(borderP);
                    System.out.println("========================================Players=============================================");
                    System.out.println(borderP);
                    System.out.printf("| %-4s | %-18s | %-3s | %-6s | %-10s | %-7s | %-5s | %-14s |%n",
                            "ID", "Name", "Age", "Gender", "Position", "Jersey", "Goals", "Status");
                    System.out.println(borderP);
                    for (int i = 0; i < t.getPlayers().size(); i++) {
                    	t.getPlayer(i).displayInfo();
                    	System.out.println(borderP);
                    }
                    System.out.println(" ");
                	String borderC = "+--------+----------------------+-----+--------+--------------------+-----------------+------------------------+";
                	System.out.println(borderC);
                    System.out.println("===================================================Coaches======================================================");
                    System.out.println(borderC);
                    
                    System.out.printf("| %-6s | %-20s | %-3s | %-6s | %-18s | %-15s | %-22s |%n",
                            "ID", "Name", "Age", "Gender", "Qualification", "Role", "Team");
                    
                    System.out.println(borderC);
                    for (int i = 0; i < t.getCoaches().size(); i++) {
                    	t.getCoach(i).displayInfo();
                    	System.out.println(borderC);
                    }
                }
            	
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
	
	private void stadiumMenu() {
		int choice = -1;
		while (choice != 0) {
			System.out.println("\n------------------------- STADIUMS AND OFFICIALS ----------------------------");
            System.out.println("[1]. Register stadium     [2]. List stadiums       [3]. Change field condition");
            System.out.println("[4]. Register official    [5]. List officials      [0]. Back");
            choice = readInt("Select Option:  ");
            try {
            	if (choice == 1) {
                    league.registerStadium(new Stadium(readString("Stadium ID (e.g. STD-000): "), readString("Name: "),
                            readString("Location: "), readInt("Seating capacity: "),
                            readString("Field condition (EXCELLENT/GOOD/FAIR/POOR/CLOSED): "),
                            readDouble("Ticket price (J$, includes GCT): ")));
                    System.out.println("Stadium registered.");
                    
                } else if (choice == 2) {
                    if (league.getStadiumCount() == 0) System.out.println("No stadiums yet.");
                    System.out.println("========================== STADIUMS ==============================");
                    for (int i = 0; i < league.getStadiumCount(); i++) {
                    	System.out.print("[" + (i + 1) + "]");
                    	System.out.println(league.getStadiums()[i].toString());//getStadiums returns a Stadium[]
                    }
                    
                } else if (choice == 3) {
                    validStadium(readString("Stadium ID (e.g. STD-000): ")).setFieldCondition(readString("New condition (EXCELLENT/GOOD/FAIR/POOR/CLOSED): "));
                    System.out.println("Updated.");
                    
                } else if (choice == 4) {
                    league.registerOfficial(new MatchOfficial(readString("Official ID (e.g. OFF-003): "), readString("Name: "),
                            readInt("Age: "), readString("Gender: "), readString("Role (REFEREE/ASSISTANT REFEREE/FOURTH OFFICIAL): "),
                            readString("Rank (FIFA/National/Regional):"), Boolean.parseBoolean(readString("Available (True/False): "))));
                    System.out.println("Official registered.");
                    
                } else if (choice == 5) {
                    if (league.getOfficialCount() == 0) System.out.println("No officials yet.");
                    System.out.println("========================== MATCH OFFICIALS ==============================");
                    for (int i = 0; i < league.getOfficialCount(); i++) {
                    	System.out.print("\n=[" + (i + 1) + "]");
                    	league.getOfficials()[i].displayInfo();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void fixtureMenu() {
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n---------------------------- FIXTURES -------------------------------");
            System.out.println("[1]. Create fixture       [2]. List fixtures       [3]. Assign official");
            System.out.println("[4]. Record result        [0]. Back");
            choice = readInt("Select Option:  ");
            try {
                if (choice == 1) {
                    String id = readString("Fixture ID (e.g. FIX-000): ");
                    FootballTeam home = validTeam(readString("Home team reg no: "));
                    FootballTeam away = validTeam(readString("Away team reg no: "));
                    Stadium stadium = validStadium(readString("Stadium ID: "));
                    String date = readString("Date (dd-mm-yyyy): ");
                    String time = readString("Time (HH:mm): ");
                    league.createFixture(id, home, away, stadium, date, time);
                    System.out.println("Fixture created.");
                    
                } else if (choice == 2) {
                    if (league.getFixtureCount() == 0) System.out.println("No fixtures yet.");
                    for (int i = 0; i < league.getFixtureCount(); i++) {
                    	System.out.print("\n=[" + (i + 1) + "]");
                    	System.out.println(league.getFixtures()[i].toString());
                    }
                    
                } else if (choice == 3) {
                    Fixture f = validFixture(readString("Fixture ID (e.g. FIX-000): "));
                    MatchOfficial o = league.findOfficial(readString("Official ID (e.g. OFF-000): "));
                    league.assignOfficial(f, o);
                    System.out.println("Official assigned.");
                    
                } else if (choice == 4) {
                    league.recordResult(readString("Fixture ID (e.g. FIX-000): "), readInt("Home score: "), readInt("Away score: "));
                    System.out.println("Result recorded.");
                }            	
            }catch(Exception e) {
            	System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void ticketMenu() {
		int choice = -1;
		while(choice != 0) {
			System.out.println("\n-------------------------- SPECTATORS AND TICKETS ---------------------------");
            System.out.println("[1]. Register spectator   [2]. Sell ticket   [3]. Seats left for a fixture   [0]. Back");
            choice = readInt("Select Option:  ");
            try {
            	if (choice == 1) {
                    if (spectatorCount >= MAX_SPECTATORS) throw new InvalidDataException("Spectator list is full.");
                    Spectator s = new Spectator(readString("Spectator ID (e.g. SPEC-000): "), readString("Name: "), readInt("Age: "),
                            readString("Gender: "), readString("Contact number: "));
                    if (validSpectator(s.getId()) != null) throw new InvalidDataException("Spectator ID already exists.");
                    spectators[spectatorCount] = s;
                    spectatorCount++;
                    System.out.println("Spectator registered.");
                    
                } else if (choice == 2) {
                    Fixture f = validFixture(readString("Fixture ID (e.g. FIX-000): "));
                    Spectator s = validSpectator(readString("Spectator ID (e.g. SPEC-000): "));
                    if (s == null) throw new InvalidDataException("Spectator not found.");
                    Ticket t = f.sellTicket(s);
                    System.out.printf("Ticket %s sold. Seat %d. Price J$%.2f (includes GCT J$%.2f)%n",
                            t.getTicketId(), t.getSeatNumber(), t.getPrice(), t.getGctAmount());
                    
                } else if (choice == 3) {
                    Fixture f = validFixture(readString("Fixture ID (e.g. FIX-000): "));
                    System.out.println("Seats left: " + f.getStadium().getAvailableSeats(f.getTicketsSold())
                            + " of " + f.getStadium().getSeatingCapacity());
                }
            }catch (Exception e) {
            	System.out.println("Error: " + e.getMessage());
            }
		}
	}
	
	private void shopMenu() {
		int choice = -1;
		Stadium stadium;
		try {
			stadium = validStadium(readString("Which stadium's shop? Stadium ID: "));
		} catch (InvalidDataException e) {
			System.out.println("Error: " + e.getMessage());
			return;
		}
		StadiumShop shop = stadium.getShop();
        String fileName = fileManager.path("inventory_" + stadium.getStadiumId() + ".dat");
        try {
			loadInventory(shop, fileName);
		}catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		while (choice != 0) {
			System.out.println("\n-------------------- SHOP at " + stadium.getName() + " --------------------");
			System.out.println("[1]. Add merchandise      [2]. Add food/drink      [3]. List products");
			System.out.println("[4]. Restock              [5]. Remove product      [6]. Make a sale");
			System.out.println("[7]. Save inventory                                [8]. Load inventory from file");
	        System.out.println("[9]. View one record from the file (by position) [0]. Back");
			choice = readInt("Select Option: ");
			try {
				if (choice == 1) {
					shop.addProduct(new Merchandise(readString("Product ID (e.g. MER-000): "), readString("Name: "),
							readDouble("Price (J$, includes GCT): "), readInt("Quantity: "),
							readString("Type: "), readString("Size: ")));
					System.out.println("Merchandise added.");
					
				} else if (choice == 2) {
					shop.addProduct(new FoodItem(readString("Product ID(e.g. FOOD-000): "), readString("Name: "),
							readDouble("Price (J$, includes GCT): "), readInt("Quantity: "),
							readString("Type (FOOD/BEVERAGE): "), readString("Allergen info: ")));
					System.out.println("Food/drink added.");
					
				} else if (choice == 3) {
					if (shop.getProductCount() == 0) System.out.println("No products yet.");
					System.out.println("================================ PRODUCTS ============================");
					for (int i = 0; i < shop.getProductCount(); i++) {
						System.out.print("[" + (i + 1) + "]");
						System.out.println(shop.getProduct(i).toString());
					}
					
				} else if (choice == 4) {
					shop.restock(readString("Product ID: "), readInt("Quantity to add: "));
					System.out.println("Restocked.");
					
				} else if (choice == 5) {
					shop.removeProduct(readString("Product ID: "));
					System.out.println("Product removed.");
					
				} else if (choice == 6) {
					makeSale(shop);
				} else if (choice == 7) {
                     saveInventory(shop, fileName);
                 } else if (choice == 8) {
                     loadInventory(shop, fileName);
                 } else if (choice == 9) {
                     InventoryManager file = new InventoryManager(fileName);
                     Product p = file.readProduct(readInt("Record position: "));
                     file.close();
                     System.out.println(p == null ? "No record at that position." : p.toString());
                 }
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
		
	private void makeSale(StadiumShop shop) throws Exception {
		Spectator s = validSpectator(readString("Spectator ID (e.g. SPEC-000): "));
		if (s == null) throw new InvalidDataException("Spectator not found.");
		SaleTransaction sale = shop.startTransaction(s);
		String more = "Y";
		
		while (more.equalsIgnoreCase("Y")) {
			Product p = shop.findProduct(readString("Product ID: "));
			if (p == null) throw new InvalidDataException("Product not found.");
			sale.addItem(p, readInt("Quantity: "));
			more = readString("Add another item? (Y/N): ");
		}
		
		System.out.printf("Total due: J$%.2f%n", sale.getTotal());
		double change = shop.completeSale(sale, readDouble("Amount paid: J$"));
		sale.printReceipt();
		System.out.printf("Change: J$%.2f%n", change);
	}

    private void saveInventory(StadiumShop shop, String fileName) throws IOException {
        InventoryManager file = new InventoryManager(fileName);
        file.clear();
        for (int i = 0; i < shop.getProductCount(); i++) {
            file.writeProduct(i, shop.getProduct(i));
        }
        file.close();
        System.out.println(shop.getProductCount() + " products saved.");
    }

    private void loadInventory(StadiumShop shop, String fileName) throws Exception {
        InventoryManager file = new InventoryManager(fileName);
        int loaded = 0;
        for (int i = 0; i < file.getRecordCount(); i++) {
            Product p = file.readProduct(i + 1);
            if (p != null && shop.findProduct(p.getProductId()) == null) {
                shop.addProduct(p);
                loaded++;
            }
        }
        file.close();
        System.out.println(loaded + " products loaded.");
    }
    private void reportMenu() {
    	int choice = -1;
    	while (choice != 0) {
    		System.out.println("\n------------------------- REPORTS --------------------------");
    		System.out.println("[1]. Fixture schedule     [2]. Ticket sales        [3]. Shop sales");
    		System.out.println("[4]. Top scorers          [5]. Save all reports to a file");
    		System.out.println("[0]. Back");
    		choice = readInt("Select Option: ");
    		try {
    			if (choice == 1) System.out.println(reports.fixtureScheduleReport());
    			else if (choice == 2) System.out.println(reports.ticketSalesReport());
    			else if (choice == 3) System.out.println(reports.shopSalesReport());
    			else if (choice == 4) System.out.println(reports.topScorersReport());
    			else if (choice == 5) {
    				String all = reports.fixtureScheduleReport() + "\n" + reports.ticketSalesReport() + "\n"
    						+ reports.shopSalesReport() + "\n" + reports.topScorersReport();
    				reports.saveReport(all, fileManager.path("report.txt"));
    				System.out.println("Reports Save Sucessfully ");
    			}
    		} catch (Exception e) {
    			System.out.println("Error: " + e.getMessage());
    		}
    	}
    }

    private void saveAll() {
        try {
            fileManager.saveTeams(league.getTeams(), league.getTeamCount());
            fileManager.savePlayers(league.getTeams(), league.getTeamCount());
            fileManager.saveCoaches(league.getTeams(), league.getTeamCount());
            fileManager.saveStadiums(league.getStadiums(), league.getStadiumCount());
            fileManager.saveOfficials(league.getOfficials(), league.getOfficialCount());
            fileManager.saveSpectators(spectators, spectatorCount);
            fileManager.saveFixtures(league.getFixtures(), league.getFixtureCount());
            fileManager.saveTickets(league.getFixtures(), league.getFixtureCount());
            System.out.println("All data saved.");
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }
    
	private void loadAll() {
	    try {
	        FootballLeague fresh = new FootballLeague(league.getLeagueName(), league.getSeason(), league.getCommissioner());//Fresh Vegetable - Tony Rebel
	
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
	
	        league = fresh;                                  
            spectators = newSpectators;
            spectatorCount = Math.min(loadedSpectators.length, MAX_SPECTATORS);
            reports = new Reports(league);
            
	        System.out.println("Loaded " + teams.length + " teams, " + stadiums.length + " stadiums, "
	                + officials.length + " officials, " + fixtures.length + " fixtures.");
	    } catch (Exception e) {
	        System.out.println("Could not load: " + e.getMessage());
	    }
	}
	
	//Helpers
	private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim().replace(",", " ");
    }
    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readString(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }
    private double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readString(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
    private FootballTeam validTeam(String regNo) throws InvalidDataException {
        FootballTeam t = league.findTeam(regNo);
        if (t == null) throw new InvalidDataException("Team " + regNo + " not found.");
        return t;
    }

    private Stadium validStadium(String id) throws InvalidDataException {
        Stadium s = league.findStadium(id);
        if (s == null) throw new InvalidDataException("Stadium " + id + " not found.");
        return s;
    }

    private Fixture validFixture(String id) throws InvalidDataException {
        Fixture f = league.findFixture(id);
        if (f == null) throw new InvalidDataException("Fixture " + id + " not found.");
        return f;
    }
    private Spectator validSpectator(String id) {
        for (int i = 0; i < spectatorCount; i++) {
            if (spectators[i].getId().equalsIgnoreCase(id)) return spectators[i];
        }
        return null;
    }
}
