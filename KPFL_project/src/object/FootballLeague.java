package object;

import exceptions.InvalidDataException;
import exceptions.SchedulingConflictException;
import exceptions.TeamNotEligibleException;

public class FootballLeague {

    public static final int MAX_TEAMS = 20;
    public static final int MAX_STADIUMS = 10;
    public static final int MAX_OFFICIALS = 30;
    public static final int MAX_FIXTURES = 100;

    private String leagueName;
    private String season;
    private LeagueCommissioner commissioner;

    private FootballTeam[] teams = new FootballTeam[MAX_TEAMS];
    private int teamCount = 0;
    private Stadium[] stadiums = new Stadium[MAX_STADIUMS];
    private int stadiumCount = 0;
    private MatchOfficial[] officials = new MatchOfficial[MAX_OFFICIALS];
    private int officialCount = 0;
    private Fixture[] fixtures = new Fixture[MAX_FIXTURES];
    private int fixtureCount = 0;

    public FootballLeague(String leagueName, String season, LeagueCommissioner commissioner) {
        this.leagueName = leagueName;
        this.season = season;
        this.commissioner = commissioner;
    }

    public String getLeagueName() { return leagueName; }
    public String getSeason() { return season; }
    public LeagueCommissioner getCommissioner() { return commissioner; }

    public FootballTeam[] getTeams() { return teams; }
    public int getTeamCount() { return teamCount; }
    public Stadium[] getStadiums() { return stadiums; }
    public int getStadiumCount() { return stadiumCount; }
    public MatchOfficial[] getOfficials() { return officials; }
    public int getOfficialCount() { return officialCount; }
    public Fixture[] getFixtures() { return fixtures; }
    public int getFixtureCount() { return fixtureCount; }

    // ----- teams -----
    public void registerTeam(FootballTeam team) throws InvalidDataException {
        if (team == null) {
            throw new InvalidDataException("Team cannot be empty.");
        }
        if (teamCount >= MAX_TEAMS) {
            throw new InvalidDataException("The league is full (" + MAX_TEAMS + " teams).");
        }
        if (findTeam(team.getRegistrationNumber()) != null) {
            throw new InvalidDataException("Registration number " + team.getRegistrationNumber() + " already exists.");
        }
        teams[teamCount] = team;
        teamCount++;
    }

    public FootballTeam findTeam(String registrationNo) {
        for (int i = 0; i < teamCount; i++) {
            if (teams[i].getRegistrationNumber().equalsIgnoreCase(registrationNo)) {
                return teams[i];
            }
        }
        return null;
    }

    public FootballTeam searchTeam(String keyword) {
        for (int i = 0; i < teamCount; i++) {
            if (teams[i].getRegistrationNumber().equalsIgnoreCase(keyword)
                    || teams[i].getTeamName().equalsIgnoreCase(keyword)) {
                return teams[i];
            }
        }
        return null;
    }

    public void registerStadium(Stadium stadium) throws InvalidDataException {
        if (stadium == null) {
            throw new InvalidDataException("Stadium cannot be empty.");
        }
        if (stadiumCount >= MAX_STADIUMS) {
            throw new InvalidDataException("No more stadiums can be registered.");
        }
        if (findStadium(stadium.getStadiumId()) != null) {
            throw new InvalidDataException("Stadium ID " + stadium.getStadiumId() + " already exists.");
        }
        stadiums[stadiumCount] = stadium;
        stadiumCount++;
    }

    public Stadium findStadium(String stadiumId) {
        for (int i = 0; i < stadiumCount; i++) {
            if (stadiums[i].getStadiumId().equalsIgnoreCase(stadiumId)) {
                return stadiums[i];
            }
        }
        return null;
    }

    public void registerOfficial(MatchOfficial official) throws InvalidDataException {
        if (official == null) {
            throw new InvalidDataException("Official cannot be empty.");
        }
        if (officialCount >= MAX_OFFICIALS) {
            throw new InvalidDataException("No more officials can be registered.");
        }
        if (findOfficial(official.getId()) != null) {
            throw new InvalidDataException("Official ID " + official.getId() + " already exists.");
        }
        officials[officialCount] = official;
        officialCount++;
    }

    public MatchOfficial findOfficial(String personId) {
        for (int i = 0; i < officialCount; i++) {
            if (officials[i].getId().equalsIgnoreCase(personId)) {
                return officials[i];
            }
        }
        return null;
    }

    // ----- fixtures -----
    public Fixture createFixture(String fixtureId, FootballTeam home, FootballTeam away, Stadium stadium,
                                 String date, String time)
            throws TeamNotEligibleException, SchedulingConflictException, InvalidDataException {
       if (home == null || away == null || stadium == null) {
            throw new InvalidDataException("Home team, away team and stadium must all exist.");
        }
        if (home == away || home.getRegistrationNumber().equalsIgnoreCase(away.getRegistrationNumber())) {
            throw new InvalidDataException("Home team and away team cannot be the same.");
        }
        if (!home.isEligible()) {
            throw new TeamNotEligibleException(home.getTeamName() + " is not registered/approved (status: " + home.getStatus() + ").");
        }
        if (!away.isEligible()) {
            throw new TeamNotEligibleException(away.getTeamName() + " is not registered/approved (status: " + away.getStatus() + ").");
        }
        if (!stadium.isUsable()) {
            throw new InvalidDataException(stadium.getName() + " is closed and cannot host a match.");
        }
        if (fixtureCount >= MAX_FIXTURES) {
            throw new InvalidDataException("No more fixtures can be created.");
        }
        if (findFixture(fixtureId) != null) {
            throw new InvalidDataException("Fixture ID " + fixtureId + " already exists.");
        }
        Fixture fixture = new Fixture(fixtureId, home, away, stadium, date, time);
        for (int i = 0; i < fixtureCount; i++) {
            if (fixtures[i].getStatus().equalsIgnoreCase("Scheduled") && fixtures[i].clashesWith(fixture)) {
                throw new SchedulingConflictException("Clash with fixture " + fixtures[i].getFixtureId()
                        + " (same date/time and the same team or stadium).");
            }
        }
        fixtures[fixtureCount] = fixture;
        fixtureCount++;
        return fixture;
    }

    public void addLoadedFixture(Fixture fixture) throws InvalidDataException {
        if (fixtureCount >= MAX_FIXTURES) {
            throw new InvalidDataException("No more fixtures can be loaded.");
        }
        fixtures[fixtureCount] = fixture;
        fixtureCount++;
    }

    public Fixture findFixture(String fixtureId) {
        for (int i = 0; i < fixtureCount; i++) {
            if (fixtures[i].getFixtureId().equalsIgnoreCase(fixtureId)) {
                return fixtures[i];
            }
        }
        return null;
    }

    public void assignOfficial(Fixture fixture, MatchOfficial official)
            throws SchedulingConflictException, InvalidDataException {
        if (fixture == null || official == null) {
            throw new InvalidDataException("Fixture or official not found.");
        }
        if (!official.isAvailable()) {
            throw new InvalidDataException(official.getName() + " is not available.");
        }
        for (int i = 0; i < fixtureCount; i++) {
            Fixture other = fixtures[i];
            if (other != fixture && other.sameSlot(fixture) && other.hasOfficial(official)) {
                throw new SchedulingConflictException(official.getName() + " is already assigned to fixture "
                        + other.getFixtureId() + " at the same date and time.");
            }
        }
        fixture.assignOfficial(official);
    }

    public void recordResult(String fixtureId, int homeScore, int awayScore) throws InvalidDataException {
        Fixture fixture = findFixture(fixtureId);
        if (fixture == null) {
            throw new InvalidDataException("Fixture " + fixtureId + " not found.");
        }
        fixture.recordResult(homeScore, awayScore); 
        fixture.complete();
    }
}
