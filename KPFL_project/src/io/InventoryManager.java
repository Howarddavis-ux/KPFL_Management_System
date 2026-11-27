package io;

import java.io.IOException;
import java.io.RandomAccessFile;

import object.FoodItem;
import object.Merchandise;
import object.Product;

public class InventoryManager {
	public static final int RECORD_SIZE = 154;//bytes
	private RandomAccessFile ranFile;
	
	public InventoryManager(String fileName) throws IOException {
		ranFile = new RandomAccessFile(fileName, "rw");
		
	}
	
	public void writeProduct(int index, Product product) throws IOException {
		char type = 'F';//FoodItem by defualt
		ranFile.seek((long)index * RECORD_SIZE);
		if (product.getCategory().equalsIgnoreCase("Merchandise")) {
		    type = 'M';
		}
		ranFile.writeChar(type);
        writeFixed(product.getProductId(), 10);
        writeFixed(product.getName(), 30);
        ranFile.writeDouble(product.getUnitPrice());
        ranFile.writeInt(product.getQuantityInStock());
        writeFixed(product.getExtra1(), 15);
        writeFixed(product.getExtra2(), 15);
	}
	
	public Product readProduct(int position) throws IOException {
		int truePosition = position - 1;
        if (truePosition < 0 || truePosition >= getRecordCount()) {
            return null;
        }
        ranFile.seek((long) truePosition * RECORD_SIZE);
        char type = ranFile.readChar();
        String id = readFixed(10);
        String name = readFixed(30);
        double price = ranFile.readDouble();
        int stock = ranFile.readInt();
        String extra1 = readFixed(15);
        String extra2 = readFixed(15);
        try {
            if (type == 'M') {
                return new Merchandise(id, name, price, stock, extra1, extra2);
            }
            return new FoodItem(id, name, price, stock, extra1, extra2);
        } catch (Exception e) {
            throw new IOException("Corrupt record at position " + truePosition);
        }
    }

    public void updateStock(int position, int newStock) throws IOException {
    	int truePosition = position - 1;
        if (truePosition < 0 || truePosition >= getRecordCount()) {
            throw new IOException("No record at position " + position);
        }
        ranFile.seek((long) truePosition * RECORD_SIZE + 90);
        ranFile.writeInt(newStock);
    }

    public int getRecordCount() throws IOException {
        return (int) (ranFile.length() / RECORD_SIZE);
    }

    public void clear() throws IOException {
        ranFile.setLength(0);
    }

    public void close() throws IOException {
        ranFile.close();
    }
	
    //Solution for line jumping
    private void writeFixed(String text, int length) throws IOException { // Source - https://stackoverflow.com/q/74173549
        StringBuilder sb = new StringBuilder(text == null ? "" : text);   // Posted by Tuan Do
        while (sb.length() < length) {
            sb.append(' ');
        }
        sb.setLength(length);           // cuts long text
        ranFile.writeChars(sb.toString());
    }

    private String readFixed(int length) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ranFile.readChar());
        }
        return sb.toString().trim();
    }

}
