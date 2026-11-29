package object;

public class Fixture {
	// Attributes
	private static final int MAX_OFFICIALS = 4; // private protects the attributes through encapsulation and static
												// final makes MAX_OFFICIALS a constant shared by the class

	private String fixtureId;
	private FootballTeam homeTeam;
	private FootballTeam awayTeam;
	private Stadium stadium;
	private String date;
	private String time;
	private String status;
	private MatchOfficial[] officials;
	private int officialCount;
	private int homeScore;
	private int awayScore;
	private boolean resultRecorded;
	private Ticket[] tickets;
	private int ticketsSold;

	// Default Constructor
	public Fixture() {
		// array attributes - initialized so that they are ready to use for storing
		// officials and tickets
		this.status = "Scheduled";
		this.officials = new MatchOfficial[MAX_OFFICIALS];
		this.tickets = new Ticket[0];
	}

	// Primary Constructor (or parameterized constructor)
	public Fixture(String fixtureId, FootballTeam homeTeam, FootballTeam awayTeam, Stadium stadium, String date,
			String time) {
		// allows for fixture details when creating a new match
		setFixtureId(fixtureId);
		setHomeTeam(homeTeam);
		setAwayTeam(awayTeam);
		setStadium(stadium);
		setDate(date);
		setTime(time);

		this.status = "Scheduled";

		this.officials = new MatchOfficial[MAX_OFFICIALS];
		this.tickets = new Ticket[0];

		this.officialCount = 0;
		this.homeScore = 0;
		this.awayScore = 0;
		this.resultRecorded = false;
		this.ticketsSold = 0;
	}

	// Copy Constructor
	public Fixture(Fixture obj) {// copy constructor receives an existing Fixture object
		if (obj == null) {
			throw new IllegalArgumentException("Fixture cannot be null.");// validation check block - prevents someone
																			// from trying to copy a fixture that does
																			// not exist
		}

		this.fixtureId = obj.fixtureId;// copies an attribute of an existing fixture ID into new Fixture obj
		this.homeTeam = obj.homeTeam;
		this.awayTeam = obj.awayTeam;
		this.stadium = obj.stadium;
		this.date = obj.date;
		this.time = obj.time;
		this.status = obj.status;

		// creates a copy - two separate arrays containing the same elements... .clone()
		// copies the elements in a new array but does not create new copies of the
		// individual officials or tickets. It is a shallow copy, meaning it copies
		// their references, not the actual objects.
		this.officials = obj.officials.clone();
		this.tickets = obj.tickets.clone();

		this.officialCount = obj.officialCount;
		this.homeScore = obj.homeScore;
		this.awayScore = obj.awayScore;
		this.resultRecorded = obj.resultRecorded;
		this.ticketsSold = obj.ticketsSold;
	}

	// Getters and Setters
	public String getFixtureId() {
		return fixtureId;
	}

	public void setFixtureId(String fixtureId) {
		if (fixtureId == null || fixtureId.trim().isEmpty()) {// validation check block: checks whether fixtureID was
																// left empty - trim() removes spaces from beginning and
																// end - isEmpty() checks whether anything remains and
																// rejects blank IDs
			throw new IllegalArgumentException("Fixture ID cannot be empty.");// rejects null or blank values - prevents
																				// invalid ID from being accepted.
																				// FixtureId needed for creating and
																				// displaying fixtures
		}
		this.fixtureId = fixtureId.trim();
	}

	public FootballTeam getHomeTeam() {
		return homeTeam;
	}

	public void setHomeTeam(FootballTeam homeTeam) {
		this.homeTeam = homeTeam;
	}

	public FootballTeam getAwayTeam() {
		return awayTeam;
	}

	public void setAwayTeam(FootballTeam awayTeam) {
		this.awayTeam = awayTeam;
	}

	public Stadium getStadium() {
		return stadium;
	}

	public void setStadium(Stadium stadium) {
		this.stadium = stadium;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		if (date == null || date.trim().isEmpty()) {// validation check block: checks whether date was left empty -
													// trim() removes spaces from beginning and end - isEmpty() checks
													// whether anything remains and rejects blank dates
			throw new IllegalArgumentException("Fixture date cannot be empty.");// rejects null or blank values
		}

		this.date = date.trim();
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		if (time == null || time.trim().isEmpty()) {// validation check block: checks whether time was left empty -
													// trim() removes spaces from beginning and end - isEmpty() checks
													// whether anything remains and rejects blank dates
			throw new IllegalArgumentException("Fixture time cannot be empty.");// rejects null or blank values
		}
		this.time = time.trim();
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {// default status is "Scheduled". Status should have "Scheduled", "In
											// Progress" or "Completed"
		if (status == null || status.trim().isEmpty()) {// validation check block: checks whether status was left empty
														// - trim() removes spaces from beginning and end - isEmpty()
														// checks whether anything remains and rejects blank dates
			throw new IllegalArgumentException("Fixture status cannot be empty.");// rejects null or blank values
		}

		this.status = status.trim();
	}

	public MatchOfficial[] getOfficials() {
		return officials.clone();// .clone() protects internal officials array from being changed directly by
									// outside code. - shallow copy - individual officials are not duplicated
	}

	public void setOfficials(MatchOfficial[] officials) {
		if (officials == null)// validation check block: checks whether officials was left empty
		{
			throw new IllegalArgumentException("Officials cannot be empty.");// rejects any null or blank values
		}
		this.officials = officials.clone();// .clone() - stores shallow copy
	}

	public int getOfficialCount() {
		return officialCount;
	}

	public void setOfficialCount(int officialCount) {
		if (officialCount < 0 || officialCount > MAX_OFFICIALS)// validation check block: ensures the number of
																// officials is between 0 and MAX_OFFICIALS (4)
		{
			throw new IllegalArgumentException("Official count must be between 0 and 4.");// rejects any values outside
																							// of 0-4
		}

		this.officialCount = officialCount;
	}

	public int getHomeScore() {
		return homeScore;
	}

	public void setHomeScore(int homeScore) {
		if (homeScore < 0)// validation check block: prevents a negative home score
		{
			throw new IllegalArgumentException("Home score cannot be negative.");// rejects any negative values
		}

		this.homeScore = homeScore;
	}

	public int getAwayScore() {
		return awayScore;
	}

	public void setAwayScore(int awayScore) {
		if (awayScore < 0)// validation check block: prevents a negative away score
		{
			throw new IllegalArgumentException("Away score cannot be negative.");// rejects any negative values
		}

		this.awayScore = awayScore;
	}

	public boolean isResultRecorded() {
		return resultRecorded;
	}

	public void setResultRecorded(boolean resultRecorded) {
		this.resultRecorded = resultRecorded;
	}

	public Ticket[] getTickets() {
		return tickets.clone();// .clone() protects the internal array when info is retrieved (shallow copy -
								// individual ticket obj are not duplicated)
	}

	public void setTickets(Ticket[] tickets) {
		if (tickets == null)// validation check block: prevents tickets from being left empty.
		{
			throw new IllegalArgumentException("Tickets cannot be null.");// rejects any empty values.
		}

		this.tickets = tickets.clone();// .clone() prevents outside code from directly replacing the array stored
										// inside fixture. protects the internal array when info is entered (shallow
										// copy)
	}

	public int getTicketsSold() {
		return ticketsSold;
	}

	public void setTicketsSold(int ticketsSold) {
		if (ticketsSold < 0)// validation check block: prevents a negative number of Tickets sold
		{
			throw new IllegalArgumentException("Tickets sold cannot be negative.");// rejects any negative values
		}

		this.ticketsSold = ticketsSold;
	}

	// Methods
	public MatchOfficial getOfficial(int index) {
		// check if index is valid
		if (index < 0 || index >= officialCount)// validation check block: array indices start at 0, first official
												// would be index 0. If a index num is the same as officialCount then
												// index is invalid. prevents negative position
		{
			throw new IndexOutOfBoundsException("Invalid official index.");// blocks invalid index
		}
		// returns the official at the specified position
		return officials[index]; // retrieves one official using their position in the array
	}

	public Ticket getTicket(int index) {
		if (index < 0 || index >= tickets.length)// validation check block: tickets.length prevents accessing a position
													// outside array. array indices start at 0, first ticket would be
													// index 0. If a index num is the same as Ticket then index is
													// invalid. prevents negative position
		{
			throw new IndexOutOfBoundsException("Invalid ticket index.");// blocks invalid index
		}

		return tickets[index]; // retrieves one ticket using its position in the array
	}

	public void assignOfficial(MatchOfficial official) {
		// Validation Check 1: Ensure the official is not null
		if (official == null) {
			throw new IllegalArgumentException("Official cannot be null.");
		}

		// Validation Check 2: Ensure the fixture has space for another official
		if (officialCount >= MAX_OFFICIALS) {
			throw new IllegalArgumentException("Maximum of 4 officials allowed.");
		}

		// Validation Check 3: Prevent assigning the same official twice
		if (hasOfficial(official)) {
			throw new IllegalArgumentException("Official already assigned.");
		}

		// Add the official to the next available position
		officials[officialCount] = official;

		// Increase the official count
		officialCount++;
	}

	public boolean hasOfficial(MatchOfficial official) {
		// Check whether the official is null
		if (official == null) {
			return false;
		}

		// Search through the officials already assigned
		for (int i = 0; i < officialCount; i++) {

			if (officials[i].equals(official)
					|| (officials[i].getId() != null && officials[i].getId().equalsIgnoreCase(official.getId()))) {
				return true; // if a match is found, returns true
			}
		}
		return false; // if no official found, return false
	}

	public Ticket sellTicket(Spectator spectator) {
		// Check whether the spectator is null
		if (spectator == null) {
			throw new IllegalArgumentException("Spectator cannot be null.");
		}

		// Check whether a stadium has been assigned
		if (stadium == null) {
			throw new IllegalArgumentException("Stadium has not been assigned.");
		}

		// Check whether seats are available
		if (stadium.getAvailableSeats(ticketsSold) <= 0) {
			throw new IllegalArgumentException("Stadium is at full capacity.");
		}

		// Create a new ticket
		Ticket newTicket = new Ticket(fixtureId + "-T" + (ticketsSold + 1),
				fixtureId,
				ticketsSold + 1,
				stadium.getTicketPrice(),
				spectator);

		// Create a larger ticket array
		Ticket[] updatedTickets = new Ticket[tickets.length + 1];

		// Copy existing tickets
		for (int i = 0; i < tickets.length; i++) {
			updatedTickets[i] = tickets[i];
		}

		// Add the new ticket
		updatedTickets[tickets.length] = newTicket;

		// Update the ticket array
		tickets = updatedTickets;

		// Increase tickets sold
		ticketsSold++;

		return newTicket;
	}

	public void restoreTicket(Ticket ticket) {
		// Check whether the ticket is null
		if (ticket == null) {
			throw new IllegalArgumentException("Ticket cannot be null.");
		}
		if (ticket.getFixtureId() == null || !ticket.getFixtureId().equalsIgnoreCase(this.fixtureId)) {
			throw new IllegalArgumentException("Ticket does not belong to this fixture.");
		}

		Ticket[] updatedTickets = new Ticket[tickets.length + 1];
		for (int i = 0; i < tickets.length; i++) {
			updatedTickets[i] = tickets[i];
		}
		updatedTickets[tickets.length] = ticket;
		tickets = updatedTickets;
		ticketsSold++;
	}

	public void recordResult(int homeScore, int awayScore) {

		// Check that scores are not negative
		if (homeScore < 0 || awayScore < 0) {
			throw new IllegalArgumentException("Match scores cannot be negative.");
		}

		// Prevent recording a result more than once
		if (resultRecorded) {
			throw new IllegalArgumentException("A result has already been recorded.");
		}

		// Store the scores
		this.homeScore = homeScore;
		this.awayScore = awayScore;

		// Mark the result as recorded
		this.resultRecorded = true;
	}

	public void complete() {
		// Check whether a result has been recorded
		if (!resultRecorded) {
			throw new IllegalArgumentException("A fixture cannot be completed without a recorded result.");
		}

		// Change fixture status to Completed
		this.status = "Completed";
	}

	public void restore(String status, int homeScore, int awayScore, boolean resultRecorded) {
		// Validate the fixture status
		if (status == null || status.trim().isEmpty()) {
			throw new IllegalArgumentException("Fixture status cannot be empty.");
		}

		// Validate the scores
		if (homeScore < 0 || awayScore < 0) {
			throw new IllegalArgumentException("Match scores cannot be negative.");
		}

		// A recorded result must have valid scores
		if (!resultRecorded && (homeScore != 0 || awayScore != 0)) {
			throw new IllegalArgumentException("Scores cannot be restored unless a result is recorded.");
		}

		// Restore the saved information
		this.status = status.trim();
		this.homeScore = homeScore;
		this.awayScore = awayScore;
		this.resultRecorded = resultRecorded;
	}

	public boolean involvesTeam(FootballTeam team) {

		// Check whether the team is null
		if (team == null) {
			return false;
		}

		// Check whether the team is the home or away team
		return sameTeam(homeTeam, team) || sameTeam(awayTeam, team);
	}

	public boolean sameSlot(Fixture obj) {

		// Check whether the other fixture exists and both have date/time values
		if (obj == null || this.date == null || this.time == null || obj.date == null || obj.time == null) {
			return false;
		}

		// Compare the fixture dates and times
		return this.date.equals(obj.date) && this.time.equals(obj.time);
	}

	private static boolean sameTeam(FootballTeam a, FootballTeam b) {
		if (a == null || b == null)
			return false;
		if (a == b)
			return true;
		return a.getRegistrationNumber() != null
				&& a.getRegistrationNumber().equalsIgnoreCase(b.getRegistrationNumber());
	}

	public boolean clashesWith(Fixture obj) {

		// Check whether the other fixture exists
		if (obj == null) {
			return false;
		}

		// Fixtures cannot clash if they are not scheduled
		// for the same date and time
		if (!sameSlot(obj)) {
			return false;
		}

		// Check whether both fixtures involve the same team
		if (sameTeam(this.homeTeam, obj.homeTeam) || sameTeam(this.homeTeam, obj.awayTeam)
				|| sameTeam(this.awayTeam, obj.homeTeam) || sameTeam(this.awayTeam, obj.awayTeam)) {
			return true;
		}

		// Check whether both fixtures use the same stadium
		if (this.stadium != null && obj.stadium != null) {
			if (this.stadium == obj.stadium
					|| (this.stadium.getStadiumId() != null
							&& this.stadium.getStadiumId().equalsIgnoreCase(obj.stadium.getStadiumId()))) {
				return true;
			}
		}

		// Check whether fixtures share an official

		for (int i = 0; i < this.officialCount; i++) {
			for (int j = 0; j < obj.officialCount; j++) {
				if (this.officials[i].equals(obj.officials[j])
						|| (this.officials[i].getId() != null
								&& this.officials[i].getId().equalsIgnoreCase(obj.officials[j].getId()))) {
					return true;
				}
			}
		}

		return false;
	}

	public String toFileString() {
		String officialIds = "-";
		if (officialCount > 0) {
			officialIds = officials[0].getId();
			for (int i = 1; i < officialCount; i++) {
				officialIds = officialIds + ";" + officials[i].getId();
			}
		}
		// Convert fixture information into a comma-separated line
		return fixtureId + "," + homeTeam.getRegistrationNumber() + "," + awayTeam.getRegistrationNumber() + ","
				+ stadium.getStadiumId() + "," + date + "," + time + "," + status + "," + homeScore + ","
				+ awayScore + "," + resultRecorded + "," + officialIds;

	}

	@Override // replaces the inherited "toString" method
	public String toString() {

		return "=======Fixture Details======"
				+"\nFixture ID: " + fixtureId
				+ "\nHome Team: " + homeTeam
				+ "\nAway Team: " + awayTeam
				+ "\nStadium: " + stadium
				+ "\nDate: " + date
				+ "\nTime: " + time
				+ "\nStatus: " + status
				+ "\nHome Score: " + homeScore
				+ "\nAway Score: " + awayScore
				+ "\nResult Recorded: " + resultRecorded
				+ "\nOfficials Assigned: " + officialCount
				+ "\nTickets Sold: " + ticketsSold;

	}

}
