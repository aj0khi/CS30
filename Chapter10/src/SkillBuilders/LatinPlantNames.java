package SkillBuilders;
import java.util.Scanner;
public class LatinPlantNames 
{

	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);
		
		System.out.println( "1. Basil\n"
							+ "2. Lavender\n"
							+ "3. Parsley\n"
							+ "4. Peppermint\n"
							+ "5. Saffron\n"
							+ "6. Sage\n"
							+ "Type one of the following numbers: ");
		int flwr = input.nextInt();//gets value
		
		
		
			switch(flwr)
			{
			case 1:System.out.println("Ocimum"); break;
			case 2:System.out.println("Lavandula spica"); break;
			case 3:System.out.println("Apium"); break;
			case 4:System.out.println("Mentha piperita"); break;
			case 5:System.out.println("Crocus"); break;
			case 6:System.out.println("Salvia");
			}	
		

	}
}
