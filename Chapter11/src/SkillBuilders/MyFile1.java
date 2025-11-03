package SkillBuilders;
import java.io.*;
import java.util.Scanner;



public class MyFile1 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		File textFile;
		String path;
		
		System.out.println("Enter a file name:");
		path = input.next();
		
		textFile = new File(path);
		
		if (textFile.exists()) {
			System.out.println("File already exists");		
		}
		else {
			System.out.println("File does not exist");
		}
	}
}
