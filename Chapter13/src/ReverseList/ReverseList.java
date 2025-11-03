/*									
Program:						ReverseList.java

Last Date of this Revision:		2024/05/27
							
Purpose:						Take the user's input and create a list to which they can add values,
								then display the values in the list in reverse order.

Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/

package ReverseList;

import java.util.Scanner;

public class ReverseList 
{
	/**
	 * Main method to execute the program.
	 */
	public static void main(String[] args)
	{
		// Create a scanner object to take input from the user.
		Scanner input = new Scanner(System.in); 
		
		// Prompt the user to input the number of values they want to add to the list.
		System.out.println("How many values would you like to add to your list");
		System.out.println("Recommended: 3-5");
		// Get the selection from the user.
		int selection = input.nextInt();
		
		// Create a list object with the specified capacity.
		List list = new List(selection);
		
		// Prompt the user to input values for the list.
		int count = 0;
		while(count < selection)
		{
			// Input
			System.out.println("");
			System.out.println("Enter value: ");
			// Add the user input value to the list.
			list.push(input.next());
	
			count++;
		}
		System.out.println("");
		
		// Display the size of the list.
		System.out.println("");
		System.out.println("Stack size: " + list.checkSize());
		
		// Output loop to display the list in reverse order.
		System.out.println("The list in reverse:");
		for(int i = 0; i < selection; i++)
		{
			// Display each value in the list in reverse order.
			System.out.println(list.pop());
		}
	}
}
//screen dump
/*


How many values would you like to add to your list
Recommended: 3-5
5

Enter value: 
1

Enter value: 
2

Enter value: 
3

Enter value: 
4

Enter value: 
5


Stack size: 5
The list in reverse:
5
4
3
2
1



*/
