package object;

import exceptions.LeagueValidationException;

public class Spectator extends Person {
	private static final long serialVersionUID = 1L;

    // Attribute
    private String contactNumber;

    // Default constructor
    public Spectator()
    {
        super();
        this.contactNumber = "";
    }

    // Primary constructor
    public Spectator(String id, String name, int age,
                     String gender, String contactNumber)
                     throws LeagueValidationException
    {
        super(id, name, age, gender);
        setContactNumber(contactNumber);
    }

    // Getter
    public String getContactNumber()
    {
        return contactNumber;
    }

    // Setter
    public void setContactNumber(String contactNumber)
                 throws LeagueValidationException
    {
        if (contactNumber == null || contactNumber.trim().isEmpty())
        {
            throw new LeagueValidationException(
                "Contact number cannot be empty.");
        }

        this.contactNumber = contactNumber.trim();
    }

    @Override
    public String getRoleDescription()
    {
        return "Spectator";
    }

    @Override
    public void displayInfo()
    {
        System.out.println("=== Spectator Details ===");
        System.out.println(super.toString());
        System.out.println("Contact Number: " + contactNumber);
    }

    public String getRole()
    {
        return getRoleDescription();
    }

    public String toFileString()
    {
        return id + "," + name + "," + age + ","
                + gender + "," + contactNumber;
    }

    @Override
    public String toString()
    {
        return super.toString()
                + " | Contact Number: " + contactNumber;
    }
}
