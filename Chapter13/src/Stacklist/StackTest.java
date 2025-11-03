/*									
Program:						Stack.java

Last Date of this Revision:		2024/05/27							
Purpose:						Create methods and an array which which be used in stackList.java
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package StackList;

import java.util.ArrayList;

public class StackTest 
{

	// ArrayList to store stack elements
	ArrayList<Object> list;
	
	// Constructor to initialize the stack with a maximum number of items
	public Stack(int maxItems) 
	{
		list = new ArrayList<>(); // Instantiate the ArrayList
	}
	
	/**
	 * Return methods: Top and Pop
	 */
	
	// Returns the top element of the stack
	public Object top()
	{
		return list.get(list.size()-1);
	}
	
	// Removes and returns the top element of the stack
	public Object pop()
	{
		return (list.remove(list.size()-1));
	}
	
	/**
	 * Method: Push
	 */
	
	// Adds an element to the top of the stack
	public void push(Object input)
	{
		list.add(input);
	}
	
	/**
	 * Clear method and check if empty
	 */
	
	// Checks if the stack is empty
	public boolean isEmpty()
	{
		return list.isEmpty();
	}
	
	// Clears all elements from the stack
	public void clear()
	{
		list.clear();
	}
	
	/**
	 * Size method
	 */
	
	// Returns the number of elements in the stack
	public int checkSize()
	{
		return list.size();
	}
}

//screen dump: can be found on StackList.java
