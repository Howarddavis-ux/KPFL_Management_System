package ui;

public class MainMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	private void teamMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- TEAMS ---");
            System.out.println("1. Register team        2. Approve team        3. Suspend team");
            System.out.println("4. Add player           5. Remove player       6. Add coach");
            System.out.println("7. Remove coach         8. List teams          9. Search team");
            System.out.println("10. Show team squad     0. Back");
            try { 
            	
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

}
