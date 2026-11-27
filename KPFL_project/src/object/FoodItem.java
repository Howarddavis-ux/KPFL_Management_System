package object;

public class FoodItem extends Product
{
    // Attributes
    private String foodType;
    private String allergenInfo;

    // Default constructor
    public FoodItem()
    {
        super();
        this.foodType = "";
        this.allergenInfo = "";
    }

    // Primary constructor
    public FoodItem(String productId, String name,
                    double unitPrice, int quantityInStock,
                    String foodType, String allergenInfo)
    {
        super(productId, name, unitPrice, quantityInStock);

        this.foodType = foodType;
        this.allergenInfo = allergenInfo;
    }

    // Getters
    public String getFoodType()
    {
        return foodType;
    }

    public String getAllergenInfo()
    {
        return allergenInfo;
    }

    // Setters
    public void setFoodType(String foodType)
    {
        this.foodType = foodType;
    }

    public void setAllergenInfo(String allergenInfo)
    {
        this.allergenInfo = allergenInfo;
    }

    // Implement inherited abstract methods
    @Override
    public String getCategory()
    {
        return "FoodItem";
    }

    @Override
    public String getExtra1()
    {
        return foodType;
    }

    @Override
    public String getExtra2()
    {
        return allergenInfo;
    }

    // Display food item information
    @Override
    public String toString()
    {
        return super.toString()
                + " | Food Type: " + foodType
                + " | Allergen Information: " + allergenInfo;
    }
}