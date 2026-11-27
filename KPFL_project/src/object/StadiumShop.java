package object;

import exceptions.InsufficientPaymentException;
import exceptions.InsufficientStockException;
import exceptions.InvalidDataException;

public class StadiumShop {

    public static final int MAX_PRODUCTS = 50;
    public static final int MAX_TRANSACTIONS = 200;

    private String shopId;
    private Product[] inventory = new Product[MAX_PRODUCTS];
    private int productCount = 0;
    private SaleTransaction[] transactions = new SaleTransaction[MAX_TRANSACTIONS];
    private int transactionCount = 0;
    private int nextTransactionNumber = 1;

    public StadiumShop(String shopId) {
        this.shopId = shopId;
    }

    public String getShopId() {
        return shopId;
    }

    public int getProductCount() {
        return productCount;
    }

    public Product getProduct(int index) {
        return inventory[index];
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public SaleTransaction getTransaction(int index) {
        return transactions[index];
    }

    public void addProduct(Product product) throws InvalidDataException {
        if (product == null) {
            throw new InvalidDataException("Product cannot be empty.");
        }
        if (productCount >= MAX_PRODUCTS) {
            throw new InvalidDataException("Shop inventory is full.");
        }
        if (findProduct(product.getProductId()) != null) {
            throw new InvalidDataException("Product ID " + product.getProductId() + " already exists.");
        }
        inventory[productCount] = product;
        productCount++;
    }

    public void removeProduct(String productId) throws InvalidDataException {
        int position = -1;
        for (int i = 0; i < productCount; i++) {
            if (inventory[i].getProductId().equalsIgnoreCase(productId)) {
                position = i;
            }
        }
        if (position == -1) {
            throw new InvalidDataException("Product " + productId + " not found.");
        }
        for (int i = position; i < productCount - 1; i++) {
            inventory[i] = inventory[i + 1];     // shift everything left
        }
        productCount--;
        inventory[productCount] = null;
    }

    public Product findProduct(String productId) {
        for (int i = 0; i < productCount; i++) {
            if (inventory[i].getProductId().equalsIgnoreCase(productId)) {
                return inventory[i];
            }
        }
        return null;
    }

    public void restock(String productId, int amount) throws InvalidDataException {
        Product p = findProduct(productId);
        if (p == null) {
            throw new InvalidDataException("Product " + productId + " not found.");
        }
        p.restock(amount);
    }

    public SaleTransaction startTransaction(Spectator spectator) {
        String id = shopId + "-S" + nextTransactionNumber;
        nextTransactionNumber++;
        return new SaleTransaction(id, spectator);
    }

    public double completeSale(SaleTransaction sale, double amountPaid)
            throws InsufficientPaymentException, InsufficientStockException, InvalidDataException {
        if (sale.getItemCount() == 0) {
            throw new InvalidDataException("Nothing in the basket.");
        }
        if (transactionCount >= MAX_TRANSACTIONS) {
            throw new InvalidDataException("Transaction history is full.");
        }
        sale.calculateChange(amountPaid);                
        for (int i = 0; i < sale.getItemCount(); i++) {   
            if (sale.getQuantity(i) > sale.getProduct(i).getQuantityInStock()) {
                throw new InsufficientStockException("Not enough stock of " + sale.getProduct(i).getName());
            }
        }
        for (int i = 0; i < sale.getItemCount(); i++) {
            sale.getProduct(i).reduceStock(sale.getQuantity(i));
        }
        sale.markCompleted(amountPaid);
        transactions[transactionCount] = sale;
        transactionCount++;
        return sale.calculateChange(amountPaid);
    }

    public double getTotalSales() {
        double total = 0;
        for (int i = 0; i < transactionCount; i++) {
            if (transactions[i].isCompleted()) {
                total = total + transactions[i].getTotal();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
