package object;
/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Represents a football player in the league. Enforces minimum age requirement.
 */
import exceptions.LeagueValidationException;

public class Player extends Person
{
    private static final long serialVersionUID = 1L;

    // Assumed minimum age for senior league registration
    public static final int MIN_PLAYER_AGE = 16;

    private String position;
    private int jerseyNumber;
    private int goals;
    private String playingStatus; // e.g., Active, Injured, Suspended

    // Default constructor
    public Player()
    {
        super();
        this.position = "";
        this.jerseyNumber = 0;
        this.goals = 0;
        this.playingStatus = "Active";
    }

    // Primary constructor
    public Player(String id, String name, int age, String gender, String position, int jerseyNumber, int goals, String playingStatus) throws LeagueValidationException
    {
        super(id, name, age, gender);
        setAge(age); // Re-validate against player minimum age
        setPosition(position);
        setJerseyNumber(jerseyNumber);
        setGoals(goals);
        setPlayingStatus(playingStatus);
    }

    @Override
    public void setAge(int age) throws LeagueValidationException
    {
        if (age < MIN_PLAYER_AGE)
        {
            throw new LeagueValidationException("Player must be at least " + MIN_PLAYER_AGE + " years old.");
        }
        this.age = age;
    }

    public String getPosition()
    {
        return position;
    }

    public void setPosition(String position) throws LeagueValidationException
    {
        if (position == null || position.trim().isEmpty())
        {
            throw new LeagueValidationException("Player position cannot be empty.");
        }
        this.position = position.trim();
    }

    public int getJerseyNumber()
    {
        return jerseyNumber;
    }

    public void setJerseyNumber(int jerseyNumber) throws LeagueValidationException
    {
        if (jerseyNumber < 1 || jerseyNumber > 99)
        {
            throw new LeagueValidationException("Jersey number must be between 1 and 99.");
        }
        this.jerseyNumber = jerseyNumber;
    }

    public int getGoals()
    {
        return goals;
    }

    public void setGoals(int goals) throws LeagueValidationException
    {
        if (goals < 0)
        {
            throw new LeagueValidationException("Goals cannot be negative.");
        }
        this.goals = goals;
    }

    public void addGoals(int scored) throws LeagueValidationException
    {
        if (scored < 0)
        {
            throw new LeagueValidationException("Cannot add negative goals.");
        }
        this.goals += scored;
    }

    public String getPlayingStatus()
    {
        return playingStatus;
    }

    public void setPlayingStatus(String playingStatus) throws LeagueValidationException
    {
        if (playingStatus == null || playingStatus.trim().isEmpty())
        {
            throw new LeagueValidationException("Playing status cannot be empty.");
        }
        this.playingStatus = playingStatus.trim();
    }

    @Override
    public String getRoleDescription()
    {
        return "Player - " + position + " (#" + jerseyNumber + ")";
    }

    @Override
    public void displayInfo()
    {
        System.out.println("=== Player Details ===");
        System.out.println(super.toString());
        System.out.println("Position: " + position);
        System.out.println("Jersey Number: " + jerseyNumber);
        System.out.println("Goals Scored: " + goals);
        System.out.println("Playing Status: " + playingStatus);
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Pos: " + position + " | #" + jerseyNumber + " | Goals: " + goals + " | Status: " + playingStatus;
    }
    
    @Override
    public String toCSVString () {
        return super.toCSVString() + "," + position + "," + jerseyNumber + "," + goals + "," + playingStatus;
    }
}