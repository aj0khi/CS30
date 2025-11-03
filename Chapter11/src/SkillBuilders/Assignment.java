package SkillBuilders;

import java.io.*;
import java.util.Scanner;

public class Assignment {

	public static void main(String[] args) {
		
		File textFile = new File("C:\\Users\\16196007\\Documents\\AssignmentInstructions.txt");
		FileReader in;
		BufferedReader readFile;
		String lineOfText;
		
		
		try {
			in = new FileReader(textFile);
			readFile = new BufferedReader(in);
			while ((lineOfText = readFile.readLine()) != null) 
			
			{
				System.out.println(lineOfText);
			}
			
			readFile.close();
			in.close();
		} 
		
		catch (FileNotFoundException e) {
		System.out.println("File dpes not exist or could not be found");
		System.err.println("FileNotFoundException:" + e.getMessage());
		
	} 
		
		catch (IOException e) {
		System.out.println("problem reading file");
		System.err.println("IOException: " + e.getMessage());
		
		}
	}
}
