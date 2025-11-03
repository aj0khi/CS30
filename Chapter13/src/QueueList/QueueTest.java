/*									
Program:						QueueTest.java

Last Date of this Revision:		2024/05/27							
Purpose:						Create methods and an array which which be used in QueueList.java
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package QueueList;

import java.util.LinkedList;

public class QueueTest
{

	private LinkedList<Object> list; // LinkedList to store queue elements

	// Constructor to initialize the queue with a maximum number of items
	public Queue(int maxItems) 
	{
		list = new LinkedList<>(); // Instantiate the LinkedList
	}

	/**
	 * Methods:
	 * top - Returns the top element of the queue.
	 * remove - Removes and returns the top element of the queue.
	 * add - Adds an element to the end of the queue.
	 * isEmpty - Checks if the queue is empty.
	 * clear - Removes all elements from the queue.
	 * checkSize - Returns the number of elements in the queue.
	 */

	// Returns the top element of the queue
	public Object top()
	{
		return list.get(list.size()-1);
	}

	// Removes and returns the top element of the queue
	public Object remove()
	{
		return list.remove(list.size()-1);
	}

	// Adds an element to the end of the queue
	public void add(Object input)
	{
		list.add(input);
	}

	// Checks if the queue is empty
	public boolean isEmpty()
	{
		return list.isEmpty();
	}

	// Removes all elements from the queue
	public void clear()
	{
		list.clear();
	}

	// Returns the number of elements in the queue
	public int checkSize()
	{
		return list.size();
	}
}

//screen dump: can be found on QueueList.java
