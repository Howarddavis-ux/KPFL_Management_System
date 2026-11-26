package object;
/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Represents the league commissioner responsible for approving or suspending teams.
 */
import exceptions.LeagueValidationException;
public class LeagueCommissioner extends Person
{
    private static final long serialVersionUID = 1L;

    private String officeLocation;
    private int yearsInOffice;
    private int approvalsProcessed;

    // Default constructor
    public LeagueCommissioner()
    {
        super();
        this.officeLocation = "";
        this.yearsInOffice = 0;
        this.approvalsProcessed = 0;
    }

    // Primary constructor
    public LeagueCommissioner(String id, String name, int age, String gender, String officeLocation, int yearsInOffice) throws LeagueValidationException
    {
        super(id, name, age, gender);
        setOfficeLocation(officeLocation);
        setYearsInOffice(yearsInOffice);
        this.approvalsProcessed = 0;
    }

    public String getOfficeLocation()
    {
        return officeLocation;
    }

    public void setOfficeLocation(String officeLocation) throws LeagueValidationException
    {
        if (officeLocation == null || officeLocation.trim().isEmpty())
        {
            throw new LeagueValidationException("Office location cannot be empty.");
        }
        this.officeLocation = officeLocation.trim();
    }

    public int getYearsInOffice()
    {
        return yearsInOffice;
    }

    public void setYearsInOffice(int yearsInOffice) throws LeagueValidationException
    {
        if (yearsInOffice < 0)
        {
            throw new LeagueValidationException("Years in office cannot be negative.");
        }
        this.yearsInOffice = yearsInOffice;
    }

    public int getApprovalsProcessed()
    {
        return approvalsProcessed;
    }

    // Approves a team's registration status so they can participate in fixtures
    public void approveTeamRegistration(FootballTeam team) throws LeagueValidationException
    {
        if (team == null)
        {
            throw new LeagueValidationException("Cannot approve a null team.");
        }
        team.setStatus("Registered");
        this.approvalsProcessed++;
    }

    // Suspends a team from participating in fixtures
    public void suspendTeam(FootballTeam team) throws LeagueValidationException
    {
        if (team == null)
        {
            throw new LeagueValidationException("Cannot suspend a null team.");
        }
        team.setStatus("Suspended");
    }

    @Override
    public String getRoleDescription()
    {
        return "League Commissioner (" + officeLocation + ")";
    }

    @Override
    public void displayInfo()
    {
        System.out.println("=== League Commissioner Details ===");
        System.out.println(super.toString());
        System.out.println("Office Location: " + officeLocation);
        System.out.println("Years in Office: " + yearsInOffice);
        System.out.println("Approvals Processed: " + approvalsProcessed);
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Office: " + officeLocation + " | Years: " + yearsInOffice + " | Approvals: " + approvalsProcessed;
    }
}