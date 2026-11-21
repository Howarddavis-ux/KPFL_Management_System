package io;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileManager {
	private String directory;
	
	public FileManager(String directory) {
		this.directory = directory;
		new File(directory).mkdirs();
	}
	
	public String path(String fileName) {
		return directory + File.separator + fileName;
	}
	
	public void storeLines(String fileName, String[] lines, int count) throws IOException {
		FileWriter outFile = new FileWriter(path(fileName));
		for(int i = 0; i < count; i++) {
			outFile.write(lines[i] + "\n");
		}
		outFile.close();
		
	}
	
	public void storeLine(String fileName, String line) throws IOException {
		FileWriter outFile = new FileWriter(path(fileName));
		outFile.write(line + "\n");
		outFile.close();
	}
	
	public String[] retrieveAllLines(String fileName) throws IOException {
		File file = new File(path(fileName));
		if (!file.exists()) {
            return new String[0];
        }
		
		int count = 0;
		Scanner in = new Scanner(file);
		while(in.hasNextLine()) {
			String line = in.nextLine();
			if(!line.trim().equals("")) {
				count++;
			}
		}
		in.close();
		
		String[] lines = new String[count];
		int index = 0;
		in = new Scanner(file);
		while(in.hasNextLine()) {
			String line = in.nextLine();
			if(!line.trim().equals("")) {
				lines[index] = line.trim();
                index++;
			}
		}
		in.close();
		return lines;
		
	}
	
	/*public void saveTeams(FootballTeam[], int count) {
		
	}
	public FootballTeam[] retrieveTeams() {
		
	}
	public void saveFixtures(Fixture[], int count) {
		
	}
	public Fixture[] retrieveFixture() {
		
	}
	public void saveTickets(Ticket[], int count) {
		
	}*/


}
