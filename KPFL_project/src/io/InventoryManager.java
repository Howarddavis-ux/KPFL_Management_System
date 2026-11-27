package io;

import java.io.IOException;
import java.io.RandomAccessFile;

public class InventoryManager {
	public static final int RECORD_SIZE = 154;//bytes
	private RandomAccessFile ranFile;
	
	public InventoryManager(String fileName) throws IOException {
		ranFile = new RandomAccessFile(fileName, "rw");
		
	}
	
	public void writeProduct(int index/*, Product record*/) throws IOException {
		ranFile.seek((long)index * RECORD_SIZE);
		
	}
	
	

}
