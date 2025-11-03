/*									
Program:						ReverseTest.java

Last Date of this Revision:	2024/05/27							
Purpose:						Create methods and an array which will be used in ReverseList.java
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package ReverseList;

import java.util.ArrayList;

public class ReverseTest 
{

	// ArrayList to store list elements
	ArrayList<Object> list;
	
	
	// Constructor to initialize the list with a maximum number of items
	public List(int maxItems) 
	{
		list = new ArrayList<>(); // Instantiate the ArrayList
	}
	
	/**
	  Return methods: Top and Pop
	 */
	
	// Returns the top element of the list
	public Object top()
	{
		return list.get(list.size()-1);
	}
	
	// Removes and returns the top element of the list
	public Object pop()
	{
		return (list.remove(list.size()-1));
	}
	
	/**
	  methods: Push
	 */
	
	// Adds an element to the end of the list
	public void push(Object input)
	{
		list.add(input);
	}
	
	/**
	  Clear methods and check clear
	 */
	
	// Checks if the list is empty
	public boolean isEmpty()
	{
		return list.isEmpty();
	}
	
	// Clears all elements from the list
	public void clear()
	{
		list.clear();
	}
	
	/**
	  Size methods
	 */
	
	// Returns the number of elements in the list
	public int checkSize()
	{
		return list.size();
	}
}
