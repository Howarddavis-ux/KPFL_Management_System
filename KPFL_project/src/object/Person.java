package object;
/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Abstract superclass representing a person in the Kingston Premier Football League.
 */

import exceptions.LeagueValidationException;
import java.io.Serializable;


public abstract class Person implements Serializable
{
    private static final long serialVersionUID = 1L;

    protected String id;
    protected String name;
    protected int age;
    protected String gender;

    // Default constructor
    public Person()
    {
        this.id = "";
        this.name = "";
        this.age = 0;
        this.gender = "";
    }

    // Primary constructor
    public Person(String id, String name, int age, String gender) throws LeagueValidationException
    {
        setId(id);
        setName(name);
        setAge(age);
        setGender(gender);
    }

    // Copy constructor
    public Person(Person other)
    {
        this.id = other.id;
        this.name = other.name;
        this.age = other.age;
        this.gender = other.gender;
    }

    public String getId()
    {
        return id;
    }

    public void setId(String id) throws LeagueValidationException
    {
        if (id == null || id.trim().isEmpty())
        {
            throw new LeagueValidationException("ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name) throws LeagueValidationException
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new LeagueValidationException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age) throws LeagueValidationException
    {
        if (age <= 0)
        {
            throw new LeagueValidationException("Age must be greater than zero.");
        }
        this.age = age;
    }

    public String getGender()
    {
        return gender;
    }

    public void setGender(String gender) throws LeagueValidationException
    {
        if (gender == null || gender.trim().isEmpty())
        {
            throw new LeagueValidationException("Gender cannot be empty.");
        }
        this.gender = gender.trim();
    }

    // Abstract methods to be overridden by subclasses for polymorphism
    public abstract String getRoleDescription();

    public abstract void displayInfo();

    @Override
    public String toString()
    {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Gender: " + gender;
    }
    
    public String toFileString() {
        return id + "," + name + "," + age + "," + gender;
    }
}