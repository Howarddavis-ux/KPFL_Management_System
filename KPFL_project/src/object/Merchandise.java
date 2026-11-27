package object;

public class Merchandise extends Product
{
    // Attributes
    private String merchandiseType;
    private String size;

    // Default constructor
    public Merchandise()
    {
        super();
        this.merchandiseType = "";
        this.size = "";
    }

    // Primary constructor
    public Merchandise(String productId, String name,
                       double unitPrice, int quantityInStock,
                       String merchandiseType, String size)
    {
        super(productId, name, unitPrice, quantityInStock);

        this.merchandiseType = merchandiseType;
        this.size = size;
    }

    // Getters
    public String getMerchandiseType()
    {
        return merchandiseType;
    }

    public String getSize()
    {
        return size;
    }

    // Setters
    public void setMerchandiseType(String merchandiseType)
    {
        this.merchandiseType = merchandiseType;
    }

    public void setSize(String size)
    {
        this.size = size;
    }

    // Implement inherited abstract methods
    @Override
    public String getCategory()
    {
        return "Merchandise";
    }

    @Override
    public String getExtra1()
    {
        return merchandiseType;
    }

    @Override
    public String getExtra2()
    {
        return size;
    }

    // Display merchandise information
    @Override
    public String toString()
    {
        return super.toString()
                + " | Merchandise Type: " + merchandiseType
                + " | Size: " + size;
    }
}