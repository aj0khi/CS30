package SkillBuilders;
import java.util.Scanner;
public class DivisibleBy3 
{

	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);


		System.out.println("Enter a integer: ");
		int num = input.nextInt();//gets value
		
		if (num%3 == 0)
		{
			System.out.println("This is divisible by 3");
		}
		else
		{
			System.out.println("This is not divisible by 3");
		}
		

		
	}

}
