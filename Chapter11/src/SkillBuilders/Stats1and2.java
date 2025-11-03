package SkillBuilders;
	
	import java.io.BufferedReader;
	import java.io.BufferedWriter;
	import java.io.File;
	import java.io.FileReader;
	import java.io.FileWriter;
	import java.io.IOException;
	import java.text.NumberFormat;
	import java.util.Scanner;
	
	public class Stats1and2 
	
	
	{
		
		
		
		@SuppressWarnings("resource")
		public static void main(String[] args) 
		{
			
			NumberFormat nf = NumberFormat.getPercentInstance();
			
			File dataFile = null;
			FileReader in;
			FileWriter out;
			
			BufferedReader readFile;
			BufferedWriter writeFile;
			
			Scanner input = new Scanner(System.in);
			
			String fileName;
			double scoreValue;
			double lowScore = 100;
			double highScore= 0;
			double avgScore;
			
			String stuName;
			String score;
			
			double totalScore = 0;
			int numScore = 0;
			
			//write data file
			System.out.println("Enter file name: ");
			fileName = input.next();
			System.out.println("how many students: ");
			int numStu = input.nextInt();
			
			try 
			{
				
				dataFile = new File(fileName);
				out = new FileWriter(dataFile);
				writeFile = new BufferedWriter(out);
				
				for (int i = 0; i < numStu; i++)
				{
					
					System.out.println("Enter student name: ");
					stuName = input.next();
					
					System.out.println("Enter score: ");
					score = input.next();
					
					writeFile.write(stuName);
					writeFile.newLine();
					writeFile.write(score);
					writeFile.newLine();
					
				}
				writeFile.close();
				
			}catch(IOException e)
			{
				
				System.out.println("File could not be created");
				System.err.println("IDExeption: " + e.getMessage());
				
			}
			
			
			
			try 
			{
				
				in = new FileReader(dataFile);
				readFile = new BufferedReader(in);
				
				while((stuName = readFile.readLine()) != null)
				{
					
					score = readFile.readLine();
					System.out.println(stuName + " " + score);
					
					numScore += 1;
					
					scoreValue = Double.parseDouble(score);
					totalScore += scoreValue;
					
					if(scoreValue < lowScore)//Check for low score
					{
						
						lowScore = scoreValue;	
						
					}
					if(scoreValue > highScore)//Check for high score
					{
						
						highScore = scoreValue;
						
					}			
			
				}//end while
				avgScore = totalScore / numScore;
				System.out.println("Low score = "+ nf.format(lowScore/100));
				System.out.println("High score = "+ nf.format(highScore/100));
				System.out.println("Average score = "+ nf.format(avgScore/100));
				
				readFile.close();
				in.close();
				
			}catch(IOException e)
			{
				
				System.out.println("File could not be created");
				System.err.println("IDExeption: " + e.getMessage());
				
			}
			
			
		}
	
		
	}