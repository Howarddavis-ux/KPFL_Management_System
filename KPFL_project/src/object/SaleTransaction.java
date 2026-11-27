package object;

import exceptions.InsufficientPaymentException;
import exceptions.InsufficientStockException;
import exceptions.InvalidDataException;

public class SaleTransaction {

    public static final int MAX_ITEMS = 20;

    private String transactionId;
    private Spectator spectator;
    private Product[] products = new Product[MAX_ITEMS];
    private int[] quantities = new int[MAX_ITEMS];
    private int itemCount = 0;
    private boolean completed = false;
    private double amountPaid = 0;
    private double change = 0;

    public SaleTransaction(String transactionId, Spectator spectator) {
        this.transactionId = transactionId;
        this.spectator = spectator;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Spectator getSpectator() {
        return spectator;
    }

    public int getItemCount() {
        return itemCount;
    }

    public Product getProduct(int index) {
        return products[index];
    }

    public int getQuantity(int index) {
        return quantities[index];
    }

    public boolean isCompleted() {
        return completed;
    }

    public void addItem(Product product, int quantity)
            throws InvalidDataException, InsufficientStockException {
        if (completed) {
            throw new InvalidDataException("This sale is already completed.");
        }
        if (product == null) {
            throw new InvalidDataException("Product not found.");
        }
        if (quantity <= 0) {
            throw new InvalidDataException("Quantity must be greater than 0.");
        }
        
        for (int i = 0; i < itemCount; i++) {
            if (products[i] == product) {
                if (quantities[i] + quantity > product.getQuantityInStock()) {
                    throw new InsufficientStockException("Only " + product.getQuantityInStock()
                            + " of " + product.getName() + " in stock.");
                }
                quantities[i] = quantities[i] + quantity;
                return;
            }
        }
        if (itemCount >= MAX_ITEMS) {
            throw new InvalidDataException("Basket is full.");
        }
        if (quantity > product.getQuantityInStock()) {
            throw new InsufficientStockException("Only " + product.getQuantityInStock()
                    + " of " + product.getName() + " in stock.");
        }
        products[itemCount] = product;
        quantities[itemCount] = quantity;
        itemCount++;
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < itemCount; i++) {
            total = total + products[i].getUnitPrice() * quantities[i];
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double getSubtotal() {
        return Math.round(getTotal() / (1 + Product.GCT_RATE) * 100.0) / 100.0;
    }

    public double getGctAmount() {
        return Math.round((getTotal() - getSubtotal()) * 100.0) / 100.0;
    }

    public double calculateChange(double paid) throws InsufficientPaymentException {
        if (paid < getTotal()) {
            throw new InsufficientPaymentException("Payment of J$" + paid + " is less than the total of J$" + getTotal());
        }
        return Math.round((paid - getTotal()) * 100.0) / 100.0;
    }

    public void markCompleted(double paid) throws InsufficientPaymentException {
        change = calculateChange(paid);
        amountPaid = paid;
        completed = true;
    }

    public void printReceipt() {
        System.out.println("=====================================");
        System.out.println("   KPFL STADIUM SHOP - RECEIPT");
        System.out.println("   Transaction: " + transactionId);
        System.out.println("=====================================");
        for (int i = 0; i < itemCount; i++) {
            System.out.printf("%-18s %3d x %8.2f = %9.2f%n", products[i].getName(), quantities[i],
                    products[i].getUnitPrice(), products[i].getUnitPrice() * quantities[i]);
        }
        System.out.println("-------------------------------------");
        System.out.printf("Subtotal (before GCT): J$%10.2f%n", getSubtotal());
        System.out.printf("GCT (15%%):             J$%10.2f%n", getGctAmount());
        System.out.printf("TOTAL:                 J$%10.2f%n", getTotal());
        System.out.printf("Paid:                  J$%10.2f%n", amountPaid);
        System.out.printf("Change:                J$%10.2f%n", change);
        System.out.println("=====================================");
    }
}
