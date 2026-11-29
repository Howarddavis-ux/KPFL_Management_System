package object;


public class Stadium 
{
	//Attributes
	private String stadiumId;
	private String name;
	private String location;
	private int seatingCapacity;
	private String fieldCondition;
	private double ticketPrice;
	private StadiumShop shop;
	
	//Default Constructor
	public Stadium()
	{
		//empty...java gives instance variables default values such as null, 0, 0.0 and false...
		this.shop = new StadiumShop("SHOP-DEFAULT");
	}
	
	//Primary Constructor (or parameterized constructor)
	public Stadium(String stadiumId, String name, String location, int seatingCapacity, String fieldCondition, double ticketPrice)
	{
		this.setStadiumId(stadiumId);
		this.setName(name);
		this.setLocation(location);
		this.setSeatingCapacity(seatingCapacity);
		this.setFieldCondition(fieldCondition);
		this.setTicketPrice(ticketPrice);
		this.shop = new StadiumShop("SHOP-" + this.stadiumId);
	}//validation rules apply by calling the setters inside the primary constructor - prevents user from creating an invalid Stadium obj
	
	//Copy Constructor
	public Stadium(Stadium obj)
	{
		if (obj == null)
		{
			throw new IllegalArgumentException("Stadium cannot be null."); //validation check block : prevents copying a Stadium obj that does not exist instead of producing a NullPointerException
		}
		this.stadiumId = obj.stadiumId;
		this.name = obj.name;
		this.location = obj.location;
		this.seatingCapacity = obj.seatingCapacity;
		this.fieldCondition = obj.fieldCondition;
		this.ticketPrice = obj.ticketPrice;
		this.shop = obj.shop != null ? obj.shop : new StadiumShop("SHOP-" + this.stadiumId);
	}
	
	//Getters and Setters
	public String getStadiumId() 
	{
		return stadiumId;
	}

	public void setStadiumId(String stadiumId) 
	{
		if (stadiumId == null || stadiumId.trim().isEmpty()) //validation check block: checks whether stadium ID was left empty - trim() removes spaces from beginning and end - isEmpty() checks whether anything remains
		{
			throw new IllegalArgumentException("Stadium ID cannot be empty."); //rejects null or blank values - stadium ID needed for creating and displaying fixtures
		}
		this.stadiumId = stadiumId.trim(); //stores the ID ONLY if it passes validation
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		if (name == null || name.trim().isEmpty()) //validation check block: checks whether name was left empty - trim() removes spaces from beginning and end - isEmpty() checks whether anything remains
		{
			throw new IllegalArgumentException("Stadium name cannot be empty."); //rejects null or blank values - name needed for creating and displaying fixtures
		}
		this.name = name.trim(); //stores name ONLY if it passes validation
	}

	public String getLocation() 
	{
		return location;
	}

	public void setLocation(String location) 
	{
		if (location == null || location.trim().isEmpty()) //validation check block: checks whether location was left empty - trim() removes spaces from beginning and end - isEmpty() checks whether anything remains
		{
			throw new IllegalArgumentException("Stadium location cannot be empty."); //rejects null or blank values - location needed for creating and displaying fixtures
		}
		
		this.location = location.trim(); //stores the value ONLY if it passes validation
	}

	public int getSeatingCapacity() 
	{
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) 
	{
		if (seatingCapacity <= 0) //validation check block: checks whether capacity is zero or negative
			{
				throw new IllegalArgumentException("Seating capacity must be greater than zero."); //rejects any invalid value
			}
		
		    this.seatingCapacity = seatingCapacity; //stores the value ONLY if it passes validation
	}

	public String getFieldCondition() 
	{
		return fieldCondition;
	}

	public void setFieldCondition(String fieldCondition) 
	{
		if (fieldCondition == null || fieldCondition.trim().isEmpty()) //validation check block: checks whether condition was left empty - trim() removes spaces from beginning and end - isEmpty() checks whether anything remains
		{
			throw new IllegalArgumentException("Field condition cannot be empty."); //rejects null or blank values
		}
		
		this.fieldCondition = fieldCondition.trim(); //stores the value ONLY if it passes validation
	}

	public double getTicketPrice() 
	{
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) 
	{
		if (ticketPrice < 0) //validation check block: checks whether the ticket price is negative
		{
			throw new IllegalArgumentException("Ticket price cannot be negative."); //rejects any invalid value
		}
		
		this.ticketPrice = ticketPrice; //stores the value ONLY if it passes validation
	}

	public StadiumShop getShop() 
	{
		return shop;
	}

	public void setShop(StadiumShop shop) 
	{
		this.shop = shop;
	}
	
	//Methods
	public boolean isUsable()//checks whether stadium is suitable for a match
	{
		return fieldCondition != null
				&& !fieldCondition.trim().isEmpty()
				&& !fieldCondition.trim().equalsIgnoreCase("Closed");
	}
	
	public int getAvailableSeats(int ticketsSold)//calculates the number of available seats
	{
		if (ticketsSold < 0 || ticketsSold > seatingCapacity)
		{
			throw new IllegalArgumentException("Invalid number of tickets sold.");//validation check block: prevents negative tickets sold OR sales exceeding stadium seat capacity
		}
		
		return seatingCapacity - ticketsSold;
	}
	
	public String toFileString()//formats stadium info for saving to a file
	{
		return stadiumId + "," + name + "," + location + "," + seatingCapacity + "," + fieldCondition + "," + ticketPrice;// combines Stadium info into one String that can be written to a file. "+" joins values together and "," separates each value
	}
	
	@Override //inheritance
	public String toString()//formats stadium info for displaying on screen
	{
		return "Stadium ID: " + stadiumId
				+ " | Name: " + name
				+ " | Location: " + location
				+ " | Seating Capacity: " + seatingCapacity
				+ " | Field Condition: " + fieldCondition
				+ " | Ticket Price: $" + ticketPrice;
	}
}
