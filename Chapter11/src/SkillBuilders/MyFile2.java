package SkillBuilders;
import java.io.*;
import java.util.Scanner;



public class MyFile2 {

	public static void main(String[] args) {
		Scanner userinput = new Scanner(System.in);
		File textFile;
		
		textFile = new File("zzz.txt");
		try {
			
			textFile.createNewFile();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("do you wish to delete the file zzz.txt?: ");
		String decision = userinput.next();
		
		if (decision.equalsIgnoreCase("y")) {
		System.out.println("okay then zzz.txt will be deleted");
		textFile.delete();	
		}
		
		else {
			System.out.println("okay you can keep it then");
			}
		}
	}
