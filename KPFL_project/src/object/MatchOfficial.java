package object;
/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Represents a match official (referee, assistant referee, etc.) and tracks availability.
 */
import exceptions.LeagueValidationException;

public class MatchOfficial extends Person
{
    private static final long serialVersionUID = 1L;

    private String officiatingRole; // e.g., Referee, Assistant Referee, Fourth Official
    private String rank;            // e.g., FIFA, National, Regional
    private boolean available;

    // Default constructor
    public MatchOfficial()
    {
        super();
        this.officiatingRole = "";
        this.rank = "";
        this.available = true;
    }

    // Primary constructor
    public MatchOfficial(String id, String name, int age, String gender, String officiatingRole, String rank, boolean available) throws LeagueValidationException
    {
        super(id, name, age, gender);
        setOfficiatingRole(officiatingRole);
        setRank(rank);
        this.available = available;
    }

    public String getOfficiatingRole()
    {
        return officiatingRole;
    }

    public void setOfficiatingRole(String officiatingRole) throws LeagueValidationException
    {
        if (officiatingRole == null || officiatingRole.trim().isEmpty())
        {
            throw new LeagueValidationException("Officiating role cannot be empty.");
        }
        this.officiatingRole = officiatingRole.trim();
    }

    public String getRank()
    {
        return rank;
    }

    public void setRank(String rank) throws LeagueValidationException
    {
        if (rank == null || rank.trim().isEmpty())
        {
            throw new LeagueValidationException("Official rank cannot be empty.");
        }
        this.rank = rank.trim();
    }

    public boolean isAvailable()
    {
        return available;
    }

    public void setAvailable(boolean available)
    {
        this.available = available;
    }

    @Override
    public String getRoleDescription()
    {
        return "Match Official - " + officiatingRole + " [" + rank + "]";
    }

    @Override
    public void displayInfo()
    {
        System.out.println("=== Match Official Details ===");
        System.out.println(super.toString());
        System.out.println("Officiating Role: " + officiatingRole);
        System.out.println("Rank: " + rank);
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Role: " + officiatingRole + " | Rank: " + rank + " | Available: " + (available ? "Yes" : "No");
    }

    @Override
    public String toFileString()
    {
        return super.toFileString() + "," + officiatingRole + "," + rank + "," + available;
    }
}