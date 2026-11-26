package object;

public class Ticket
{
    // Attributes
    private String ticketId;
    private String fixtureId;
    private int seatNumber;
    private double price;
    private Spectator spectator;

    // Constant
    private static final double GCT_RATE = 0.15;

    // Default constructor
    public Ticket()
    {
        this.ticketId = "";
        this.fixtureId = "";
        this.seatNumber = 0;
        this.price = 0.0;
        this.spectator = null;
    }

    // Primary constructor
    public Ticket(String ticketId, String fixtureId,
                  int seatNumber, double price,
                  Spectator spectator)
    {
        this.ticketId = ticketId;
        this.fixtureId = fixtureId;
        setSeatNumber(seatNumber);
        setPrice(price);
        this.spectator = spectator;
    }

    // Getters
    public String getTicketId()
    {
        return ticketId;
    }

    public String getFixtureId()
    {
        return fixtureId;
    }

    public int getSeatNumber()
    {
        return seatNumber;
    }

    public double getPrice()
    {
        return price;
    }

    public Spectator getSpectator()
    {
        return spectator;
    }

    // Setters
    public void setTicketId(String ticketId)
    {
        this.ticketId = ticketId;
    }

    public void setFixtureId(String fixtureId)
    {
        this.fixtureId = fixtureId;
    }

    public void setSeatNumber(int seatNumber)
    {
        if (seatNumber < 1)
        {
            throw new IllegalArgumentException(
                "Seat number must be greater than zero.");
        }

        this.seatNumber = seatNumber;
    }

    public void setPrice(double price)
    {
        if (price < 0 || Double.isNaN(price)
                || Double.isInfinite(price))
        {
            throw new IllegalArgumentException(
                "Invalid ticket price.");
        }

        this.price = price;
    }

    public void setSpectator(Spectator spectator)
    {
        this.spectator = spectator;
    }

    // Calculate price excluding GCT
    public double getNetPrice()
    {
        return price / (1 + GCT_RATE);
    }

    // Calculate GCT included in the price
    public double getGctAmount()
    {
        return price - getNetPrice();
    }

    // Format information for file storage
    public String toFileString()
    {
        String spectatorId = "";

        if (spectator != null)
        {
            spectatorId = spectator.getId();
        }

        return ticketId + "," + fixtureId + ","
                + seatNumber + "," + price + ","
                + spectatorId;
    }

    // Display ticket information
    @Override
    public String toString()
    {
        return "Ticket ID: " + ticketId
                + " | Fixture ID: " + fixtureId
                + " | Seat Number: " + seatNumber
                + " | Price: $" + price
                + " | GCT: $" + getGctAmount()
                + " | Spectator: " + spectator;
    }
}