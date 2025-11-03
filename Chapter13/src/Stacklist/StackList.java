/*									
Program:						StackList.java

Last Date of this Revision:		2024/05/27							
Purpose:						take the users input and create a list which they can then add values too, then displays the values in the list
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package StackList;

import java.util.Scanner;

public class StackList 
{
	/**
	  Main method to execute the program.
	 */
	
	public static void main(String[] args)
	{
		// Create a scanner object to take input from the user.
		Scanner input = new Scanner(System.in); 
		
		// Prompt the user to input the number of values they want to add to the stack.
		System.out.println("How many values would you like to add to your list");
		System.out.println("Recommended: 3-5");
		// Get the selection from the user.
		int selection = input.nextInt();
		
		// Create a stack object with the specified capacity.
		Stack stack = new Stack(selection);
		
		// Prompt the user to input values for the stack.
		int count = 0;
		while(count < selection)
		{
			System.out.println("");
			System.out.println("Enter value: ");
			// Push the user input value to the stack.
			stack.push(input.next());
			count++;
		}
		System.out.println("");
		
		// Display the contents of the stack.
		while (!stack.isEmpty())
		{
			// Print the size of the stack.
			System.out.println("Stack size: " + stack.checkSize());
			// Print the top value of the stack.
			System.out.println("Top value: " + stack.top());
			// Pop and print the popped value from the stack.
			System.out.println("Popped value: " + stack.pop());
			// Print a blank line for clarity.
			System.out.println("");
		}
		System.out.println("");
		// Print a message indicating that the stack is empty.
		System.out.println("Stack is empty");
	}
}

//screen dump
/*
 How many values would you like to add to your list
Recommended: 3-5
4

Enter value: 
a

Enter value: 
b

Enter value: 
c

Enter value: 
d

Stack size: 4
Top value: d
Popped value: d

Stack size: 3
Top value: c
Popped value: c

Stack size: 2
Top value: b
Popped value: b

Stack size: 1
Top value: a
Popped value: a


Stack is empty
*/
