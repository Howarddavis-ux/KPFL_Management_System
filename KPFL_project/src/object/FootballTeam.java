package object;
/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Manages a football team's details, registration status, players, and coaches.
 */

import exceptions.LeagueValidationException;
import java.io.Serializable;
import java.util.ArrayList;

public class FootballTeam implements Serializable
{
    private static final long serialVersionUID = 1L;
    public static final int MAX_PLAYERS = 25;

    private String registrationNumber;
    private String teamName;
    private String parish;
    private int squadSize; // Maximum allowed players in the squad
    private int coachNum;
    private String status; // Registered, Unregistered, Suspended
    private ArrayList<Player> players;
    private ArrayList<Coach> coaches;

    // Default constructor
    public FootballTeam()
    {
        this.teamName = "";
        this.parish = "";
        this.registrationNumber = "";
        this.squadSize = 0;
        this.coachNum = 0;
        this.status = "Unregistered";
        this.players = new ArrayList<Player>();
        this.coaches = new ArrayList<Coach>();
    }

    // Primary constructor
    public FootballTeam(String teamName, String parish, String registrationNumber, int squadSize, String status) throws LeagueValidationException
    {
        setTeamName(teamName);
        setParish(parish);
        setRegistrationNumber(registrationNumber);
        setSquadSize(squadSize);
        setStatus(status);
        this.players = new ArrayList<Player>();
        this.coaches = new ArrayList<Coach>();
    }

    public String getTeamName()
    {
        return teamName;
    }

    public void setTeamName(String teamName) throws LeagueValidationException
    {
        if (teamName == null || teamName.trim().isEmpty())
        {
            throw new LeagueValidationException("Team name cannot be empty.");
        }
        this.teamName = teamName.trim();
    }

    public String getParish()
    {
        return parish;
    }

    public void setParish(String parish) throws LeagueValidationException
    {
        if (parish == null || parish.trim().isEmpty())
        {
            throw new LeagueValidationException("Parish cannot be empty.");
        }
        this.parish = parish.trim();
    }

    public String getRegistrationNumber()
    {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) throws LeagueValidationException
    {
        if (registrationNumber == null || registrationNumber.trim().isEmpty())
        {
            throw new LeagueValidationException("Registration number cannot be empty.");
        }
        this.registrationNumber = registrationNumber.trim();
    }

    public int getSquadSize()
    {
        return squadSize;
    }

    public void setSquadSize(int squadSize) throws LeagueValidationException
    {
        if (squadSize <= 0)
        {
            throw new LeagueValidationException("Squad size must be greater than zero.");
        }
        this.squadSize = squadSize;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status) throws LeagueValidationException
    {
        if (status == null)
        {
            throw new LeagueValidationException("Team status cannot be null.");
        }

        String formatted = status.trim();
        if (!formatted.equalsIgnoreCase("Registered") &&
            !formatted.equalsIgnoreCase("Unregistered") &&
            !formatted.equalsIgnoreCase("Suspended"))
        {
            throw new LeagueValidationException("Status must be Registered, Unregistered, or Suspended.");
        }
        this.status = formatted;
    }

    public ArrayList<Player> getPlayers()
    {
        return players;
    }

    public ArrayList<Coach> getCoaches()
    {
        return coaches;
    }

    // Used by Member 3's Fixture class to verify team eligibility
    public boolean isEligibleForFixture()
    {
        return status.equalsIgnoreCase("Registered");
    }

    // Add a player after validating squad capacity, age, and duplicates
    public void addPlayer(Player player) throws LeagueValidationException
    {
        if (player == null)
        {
            throw new LeagueValidationException("Cannot add a null player.");
        }
        if (players.size() >= squadSize)
        {
            throw new LeagueValidationException("Squad is full. Maximum squad size is " + squadSize + ".");
        }
        if (player.getAge() < Player.MIN_PLAYER_AGE)
        {
            throw new LeagueValidationException("Player does not meet the minimum age of " + Player.MIN_PLAYER_AGE + ".");
        }

        for (int i = 0; i < players.size(); i++)
        {
            Player existing = players.get(i);
            if (existing.getId().equalsIgnoreCase(player.getId()))
            {
                throw new LeagueValidationException("Player with ID " + player.getId() + " is already on the team.");
            }
            if (existing.getJerseyNumber() == player.getJerseyNumber())
            {
                throw new LeagueValidationException("Jersey number " + player.getJerseyNumber() + " is already taken.");
            }
        }

        players.add(player);
        squadSize++;
    }

    // Update an existing player's mutable details
    public boolean updatePlayer(String playerId, String newPosition, int newJerseyNumber, String newStatus) throws LeagueValidationException
    {
        Player target = searchPlayerById(playerId);
        if (target == null)
        {
            return false;
        }

        // Check if another player already uses the new jersey number
        for (int i = 0; i < players.size(); i++)
        {
            Player p = players.get(i);
            if (!p.getId().equalsIgnoreCase(playerId) && p.getJerseyNumber() == newJerseyNumber)
            {
                throw new LeagueValidationException("Jersey number " + newJerseyNumber + " is already taken.");
            }
        }

        target.setPosition(newPosition);
        target.setJerseyNumber(newJerseyNumber);
        target.setPlayingStatus(newStatus);
        return true;
    }

    // Remove a player by ID
    public boolean removePlayer(String playerId)
    {
        for (int i = 0; i < players.size(); i++)
        {
            if (players.get(i).getId().equalsIgnoreCase(playerId))
            {
                players.remove(i);
                return true;
            }
        }
        return false;
    }

    // Search for a player by ID
    public Player searchPlayerById(String playerId)
    {
        for (int i = 0; i < players.size(); i++)
        {
            if (players.get(i).getId().equalsIgnoreCase(playerId))
            {
                return players.get(i);
            }
        }
        return null;
    }

    // Add a coach to the team
    public void addCoach(Coach coach) throws LeagueValidationException
    {
        if (coach == null)
        {
            throw new LeagueValidationException("Cannot add a null coach.");
        }

        for (int i = 0; i < coaches.size(); i++)
        {
            if (coaches.get(i).getId().equalsIgnoreCase(coach.getId()))
            {
                throw new LeagueValidationException("Coach with ID " + coach.getId() + " is already assigned to this team.");
            }
        }

        coach.setTeamAssignment(this.teamName);
        coaches.add(coach);
        coachNum++;
    }

    // Remove a coach by ID
    public boolean removeCoach(String coachId)
    {
        for (int i = 0; i < coaches.size(); i++)
        {
            if (coaches.get(i).getId().equalsIgnoreCase(coachId))
            {
                coaches.get(i).setTeamAssignment("Unassigned");
                coaches.remove(i);
                return true;
            }
        }
        return false;
    }

    // Search for a coach by ID
    public Coach searchCoachById(String coachId)
    {
        for (int i = 0; i < coaches.size(); i++)
        {
            if (coaches.get(i).getId().equalsIgnoreCase(coachId))
            {
                return coaches.get(i);
            }
        }
        return null;
    }

    // Display full team information including roster and coaching staff
    public void displayTeamDetails()
    {
        System.out.println("========================================");
        System.out.println("Team Name: " + teamName);
        System.out.println("Parish: " + parish);
        System.out.println("Registration #: " + registrationNumber);
        System.out.println("Status: " + status);
        System.out.println("Squad: " + players.size() + " / " + squadSize);
        System.out.println("----------------------------------------");

        System.out.println("Coaches:");
        if (coaches.isEmpty())
        {
            System.out.println("  None assigned.");
        }
        else
        {
            for (int i = 0; i < coaches.size(); i++)
            {
                System.out.println("  - " + coaches.get(i).toString());
            }
        }

        System.out.println("Players:");
        if (players.isEmpty())
        {
            System.out.println("  No players registered.");
        }
        else
        {
            for (int i = 0; i < players.size(); i++)
            {
                System.out.println("  - " + players.get(i).toString());
            }
        }
        System.out.println("========================================");
    }
    
    @Override
    public String toString()
    {
        return teamName + " (" + parish + ") | Reg#: " + registrationNumber + " | Status: " + status + " | Players: " + players.size() + "/" + squadSize;
    }
    
    public String toCSVString() {
    	return registrationNumber + "," + teamName + "," + parish + "," + squadSize + "," + status;
    	
    }
    
    public Player getPlayer(int index) {
        return players.get(index);
    }
    public Coach getCoach(int index) {
        return coaches.get(index);
    }
    public int getCoachNum() { return coachNum; }
    
    public boolean canPlay() {
        return status.equals("REGISTERED");
    }
}