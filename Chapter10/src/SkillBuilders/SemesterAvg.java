package SkillBuilders;
import java.util.Scanner;

public class SemesterAvg 
{

	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the first grade: ");
		int grd1 = input.nextInt();//gets value
		
		System.out.println("Enter the second grade: ");
		int grd2 = input.nextInt();//gets value
		
		System.out.println("Enter the third grade: ");
		int grd3 = input.nextInt();//gets value
		
		float avg = (grd1+grd2+grd3)/3;
		
		System.out.println("The Average: " + avg);

		
	}

}
