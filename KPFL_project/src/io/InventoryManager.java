package io;

import java.io.IOException;
import java.io.RandomAccessFile;

public class InventoryManager {
	public static final int RECORD_SIZE = 1011;/*find actual size*/
	private RandomAccessFile file;
	
	public InventoryManager(String fileName) throws IOException {
		file = new RandomAccessFile(fileName, "rw");
	}
	

}
