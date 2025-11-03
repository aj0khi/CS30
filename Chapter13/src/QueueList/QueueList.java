/*									
Program:						StackList.java




Last Date of this Revision:		2024/05/27							
Purpose:						take the users input and create a list which they can then add values too, then displays the values in the list
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package QueueList;

import java.util.Scanner;

public class QueueList 
{
	/**
	  Main method to execute the program.
	 */
	
	public static void main(String[] args)
	{
		// Create a scanner object to take input from the user.
		Scanner input = new Scanner(System.in); 
		
		// Prompt the user to input the number of values they want to add to the queue.
		System.out.println("How many values would you like to add to your queue");
		System.out.println("Recommended: 3-5");
		// Get the selection from the user.
		int selection = input.nextInt();
		
		// Create a queue object with the specified capacity.
		Queue queue = new Queue(selection);
		
		// Prompt the user to input values for the queue.
		int count = 0;
		while(count < selection)
		{
			System.out.println("");
			System.out.println("Enter value: ");
			// Add the user input value to the queue.
			queue.add(input.next());
			count++;
		}
		System.out.println("");
		
		// Display the contents of the queue.
		while (!queue.isEmpty())
		{
			// Print the size of the queue.
			System.out.println("Stack size: " + queue.checkSize());
			// Print the top value of the queue.
			System.out.println("Top value: " + queue.top());
			// Remove and print the popped value from the queue.
			System.out.println("Popped value: " + queue.remove());
			// Print a blank line for clarity.
			System.out.println("");
		}
		System.out.println("");
		// Print a message indicating that the queue is empty.
		System.out.println("queue is empty");
	}
}

//screen dump
/*
How many values would you like to add to your queue
Recommended: 3-5
4

Enter value: 
one

Enter value: 
two

Enter value: 
three

Enter value: 
four

Stack size: 4
Top value: four
Popped value: four

Stack size: 3
Top value: three
Popped value: three

Stack size: 2
Top value: two
Popped value: two

Stack size: 1
Top value: one
Popped value: one


queue is empty
*/
