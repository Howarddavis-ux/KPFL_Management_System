package object;

import exceptions.LeagueValidationException;

public class Coach extends Person
{
    private static final long serialVersionUID = 1L;

    private String qualification;
    private String coachingRole; // e.g., Head Coach, Assistant Coach, Goalkeeper Coach
    private String teamAssignment;

    // Default constructor
    public Coach()
    {
        super();
        this.qualification = "";
        this.coachingRole = "";
        this.teamAssignment = "Unassigned";
    }

    // Primary constructor
    public Coach(String id, String name, int age, String gender, String qualification, String coachingRole, String teamAssignment) throws LeagueValidationException
    {
        super(id, name, age, gender);
        setQualification(qualification);
        setCoachingRole(coachingRole);
        setTeamAssignment(teamAssignment);
    }

    public String getQualification()
    {
        return qualification;
    }

    public void setQualification(String qualification) throws LeagueValidationException
    {
        if (qualification == null || qualification.trim().isEmpty())
        {
            throw new LeagueValidationException("Qualification cannot be empty.");
        }
        this.qualification = qualification.trim();
    }

    public String getCoachingRole()
    {
        return coachingRole;
    }

    public void setCoachingRole(String coachingRole) throws LeagueValidationException
    {
        if (coachingRole == null || coachingRole.trim().isEmpty())
        {
            throw new LeagueValidationException("Coaching role cannot be empty.");
        }
        this.coachingRole = coachingRole.trim();
    }

    public String getTeamAssignment()
    {
        return teamAssignment;
    }

    public void setTeamAssignment(String teamAssignment)
    {
        if (teamAssignment == null || teamAssignment.trim().isEmpty())
        {
            this.teamAssignment = "Unassigned";
        }
        else
        {
            this.teamAssignment = teamAssignment.trim();
        }
    }

    @Override
    public String getRoleDescription()
    {
        return "Coach - " + coachingRole + " (" + teamAssignment + ")";
    }

    @Override
    public void displayInfo()
    {
        System.out.printf("| %-6s | %-20s | %3d | %-6s | %-18s | %-15s | %-22s |%n",
                id, name, age, gender, qualification, coachingRole, teamAssignment);
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Role: " + coachingRole + " | Qualification: " + qualification + " | Team: " + teamAssignment;
    }
    
    @Override
    public String toFileString() {
    	return super.toFileString() + "," + qualification + "," + coachingRole + "," + teamAssignment;
    }
}