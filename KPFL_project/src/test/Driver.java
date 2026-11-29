package test;

import io.FileManager;
import io.InventoryManager;
import object.Coach;
import object.Fixture;
import object.FoodItem;
import object.FootballTeam;
import object.MatchOfficial;
import object.Merchandise;
import object.Player;
import object.Product;
import object.Spectator;
import object.Stadium;
import object.Ticket;

public class Driver {

	public static void main(String[] args) {
		try {
			FileManager manage = new FileManager("src/data");
			FileManager manage2 = new FileManager("src/data");

			Player[] players = {
					new Player("FP-101", "Andre Blake", 25, "Male", "Goalkeeper", 1, 0, "Active"),
					new Player("FP-102", "Khadija Shaw", 23, "Female", "Forward", 9, 18, "Active"),
					new Player("FP-103", "Damion Lowe", 28, "Male", "Defender", 5, 3, "Active"),
					new Player("FP-104", "Traci-Ann Campbell", 16, "Female", "Midfielder", 8, 2, "Active"),
					new Player("FP-105", "Leon Bailey", 26, "Male", "Forward", 7, 11, "Active")
			};

			Coach[] coaches = {
					new Coach("FC-001", "Theodore Whitmore", 51, "Male", "UEFA A License", "Head Coach",
							"Portmore United FC"),
					new Coach("FC-002", "Lorne Donaldson", 58, "Male", "USSF Pro License", "Head Coach",
							"Kingston Strikers SC"),
					new Coach("FC-003", "Paul Hall", 52, "Male", "UEFA Pro License", "Head Coach", "Harbour View FC")
			};

			FootballTeam team1 = new FootballTeam("FT-001", "Portmore United FC", "St. Catherine", 22, "Registered");
			team1.addPlayer(players[0]);
			team1.addPlayer(players[2]);
			team1.addCoach(coaches[0]);

			FootballTeam team2 = new FootballTeam("FT-002", "Kingston Strikers SC", "Kingston", 18, "Unregistered");
			team2.addPlayer(players[1]);
			team2.addPlayer(players[3]);
			team2.addCoach(coaches[1]);

			FootballTeam team3 = new FootballTeam("FT-003", "Harbour View FC", "Kingston", 25, "Registered");
			team3.addPlayer(players[4]);
			team3.addCoach(coaches[2]);

			FootballTeam[] teams = { team1, team2, team3 };

			manage.saveTeams(teams, teams.length);
			manage.savePlayers(teams, teams.length);
			manage.saveCoaches(teams, teams.length);

			FootballTeam[] teamsTest = manage2.loadTeams();
			manage2.loadPlayers(teamsTest);
			manage2.loadCoaches(teamsTest);

			System.out.println("=== Teams, Players & Coaches Loaded (" + teamsTest.length + ") ===");
			for (FootballTeam t : teamsTest) {
				System.out.println(t.toString() + " | Coaches: " + t.getCoachNum());
				for (Player p : t.getPlayers()) {
					System.out.println("  Player: " + p.toFileString());
				}
				for (Coach c : t.getCoaches()) {
					System.out.println("  Coach:  " + c.toFileString());
				}
			}

			Stadium[] stadiums = {
					new Stadium("STD-001", "Alex Stadium", "Kingston", 35000, "Good", 1500.00),
					new Stadium("STD-002", "Sabina Park", "Kingston", 20000, "Fair", 1200.00),
					new Stadium("STD-003", "Chen Park", "Montego Bay", 8000, "Good", 1000.00),
					new Stadium("STD-004", "Zac Stadium", "Falmouth", 25000, "Excellent", 2000.00)
			};

			manage.saveStadiums(stadiums, stadiums.length);
			Stadium[] stadTest = manage2.loadStadiums();

			System.out.println("\n=== Stadiums Loaded (" + stadTest.length + ") ===");
			for (Stadium s : stadTest) {
				System.out.println(s.toFileString());
			}

			MatchOfficial[] officials = {
					new MatchOfficial("OFF-001", "Howard Davist", 38, "Male", "Referee", "FIFA", true),
					new MatchOfficial("OFF-002", "Ojay Duhaney", 34, "Male", "Assistant Referee", "National", true),
					new MatchOfficial("OFF-003", "Stephanie Dale-Yee", 31, "Female", "Fourth Official", "Regional",false)
			};

			manage.saveOfficials(officials, officials.length);
			MatchOfficial[] officialsTest = manage2.loadOfficials();

			System.out.println("\n=== Match Officials Loaded (" + officialsTest.length + ") ===");
			for (MatchOfficial o : officialsTest) {
				System.out.println(o.toString());
			}

			Spectator[] spectators = {
					new Spectator("SPEC-001", "Micheal Jackson", 40, "Male", "876-555-0101"),
					new Spectator("SPEC-002", "Shanae Campbell", 24, "Female", "876-555-0202"),
					new Spectator("SPEC-003", "Devon Reid", 41, "Male", "876-555-0303")
			};

			manage.saveSpectators(spectators, spectators.length);
			Spectator[] spectatorsTest = manage2.loadSpectators();

			System.out.println("\n=== Spectators Loaded (" + spectatorsTest.length + ") ===");
			for (Spectator sp : spectatorsTest) {
				System.out.println(sp.toFileString());
			}

			// 7. Fixtures & 8. Tickets
			Fixture fix1 = new Fixture("FIX-001", team1, team3, stadiums[0], "2026-12-05", "16:00");
			fix1.assignOfficial(officials[0]);
			fix1.assignOfficial(officials[1]);

			Fixture fix2 = new Fixture("FIX-002", team3, team1, stadiums[1], "2026-12-12", "18:30");
			fix2.assignOfficial(officials[0]);

			Ticket[] tickets = {
					fix1.sellTicket(spectators[0]),
					fix1.sellTicket(spectators[1]),
			};

			fix1.recordResult(2, 1);
			fix1.complete();

			Fixture[] fixtures = { fix1, fix2 };

			manage.saveFixtures(fixtures, fixtures.length);
			manage.saveTickets(fixtures, fixtures.length);

			Fixture[] fixturesTest = manage2.loadFixtures(teamsTest, stadTest, officialsTest);
			manage2.loadTickets(fixturesTest, spectatorsTest);

			System.out.println(
					"\n=== Fixtures Loaded (" + fixturesTest.length + ", Tickets Saved: " + tickets.length + ") ===");
			for (Fixture f : fixturesTest) {
				System.out.println(f.toFileString() + " | Tickets loaded: " + f.getTicketsSold());
				for (Ticket tk : f.getTickets()) {
					System.out.println("  " + tk.toFileString());
				}
			}

			Merchandise[] merchandise = {
					new Merchandise("MER-001", "KPFL Home Jersey", 6500.00, 40, "JERSEY", "Large"),
			};

			FoodItem[] foodItems = {
					new FoodItem("FOOD-001", "Beef Patty", 450.00, 100, "FOOD", "Price: Too Expensive"),
					new FoodItem("FOOD-002", "Bottled Water", 250.00, 150, "BEVERAGE", "None")
			};

			Product[] products = {
					merchandise[0],
					foodItems[0],
					foodItems[1]
			};

			String inventoryPath = manage.path("inventory_" + stadiums[0].getStadiumId() + ".dat");
			InventoryManager invSave = new InventoryManager(inventoryPath);
			invSave.clear();
			for (int i = 0; i < products.length; i++) {
				invSave.writeProduct(i, products[i]);
			}
			invSave.close();

			InventoryManager invLoad = new InventoryManager(
					manage2.path("inventory_" + stadiums[0].getStadiumId() + ".dat"));
			Product[] productsTest = new Product[invLoad.getRecordCount()];
			for (int i = 0; i < productsTest.length; i++) {
				productsTest[i] = invLoad.readProduct(i + 1);
			}
			invLoad.close();

			System.out.println("\n=== Inventory Products Loaded (" + productsTest.length + ") ===");
			for (Product p : productsTest) {
				System.out.println(p.toFileString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
