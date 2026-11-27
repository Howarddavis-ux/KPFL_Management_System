package object;

public abstract class Product
{
    // Constant
    public static final double GCT_RATE = 0.15;

    // Attributes
    private String productId;
    private String name;
    private double unitPrice;
    private int quantityInStock;

    // Default constructor
    public Product()
    {
        this.productId = "";
        this.name = "";
        this.unitPrice = 0.0;
        this.quantityInStock = 0;
    }

    // Primary constructor
    public Product(String productId, String name,
                   double unitPrice, int quantityInStock)
    {
        this.productId = productId;
        this.name = name;
        setUnitPrice(unitPrice);
        setQuantityInStock(quantityInStock);
    }

    // Getters
    public String getProductId()
    {
        return productId;
    }

    public String getName()
    {
        return name;
    }

    public double getUnitPrice()
    {
        return unitPrice;
    }

    public int getQuantityInStock()
    {
        return quantityInStock;
    }

    // Setters
    public void setProductId(String productId)
    {
        this.productId = productId;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setUnitPrice(double unitPrice)
    {
        if (unitPrice < 0)
        {
            throw new IllegalArgumentException(
                "Product price cannot be negative.");
        }

        this.unitPrice = unitPrice;
    }

    public void setQuantityInStock(int quantityInStock)
    {
        if (quantityInStock < 0)
        {
            throw new IllegalArgumentException(
                "Stock quantity cannot be negative.");
        }

        this.quantityInStock = quantityInStock;
    }

    // Abstract methods
    public abstract String getCategory();

    public abstract String getExtra1();

    public abstract String getExtra2();

    // Reduce stock after a sale
    public void reduceStock(int quantity)
    {
        if (quantity <= 0)
        {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero.");
        }

        if (quantity > quantityInStock)
        {
            throw new IllegalArgumentException(
                "Insufficient stock.");
        }

        quantityInStock = quantityInStock - quantity;
    }

    // Increase stock
    public void restock(int quantity)
    {
        if (quantity <= 0)
        {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero.");
        }

        quantityInStock = quantityInStock + quantity;
    }

    // Calculate price excluding GCT
    public double getNetPrice()
    {
        return unitPrice / (1 + GCT_RATE);
    }

    // Calculate GCT
    public double getGctAmount()
    {
        return unitPrice - getNetPrice();
    }

    // Format information for file storage
    public String toFileString()
    {
        return productId + "," + name + ","
                + unitPrice + "," + quantityInStock
                + "," + getCategory()
                + "," + getExtra1()
                + "," + getExtra2();
    }

    // Display product information
    @Override
    public String toString()
    {
        return "Product ID: " + productId
                + " | Name: " + name
                + " | Price: $" + unitPrice
                + " | Stock: " + quantityInStock
                + " | Category: " + getCategory();
    }
}