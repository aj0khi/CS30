/*									
Program:						UEmployee.java	Faculty.java   Staff.java	UniversityTest.java	 	


Last Date of this Revision:		2024/05/14							
Purpose:						User should make a selection between creating a staff member and a faculty, then should fill out the given info needed to create said character	
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package Mastery1;

public abstract class UEmployee 
{
	
	
	
	//Initializing variables.
	//Each employee has name and a salary so both these variables must be in the abstract class
	private String fullName;
	private double salary;
	
	
	
	//constructor 
	//should display name and salary
	public UEmployee(String name, double pay)
	{
		
		
		fullName = name;
		salary = pay;
		
		
	}
	
	

	//printing the blue variables
	public String toString() 
	{
		
		
		return("Name: " + fullName 
			+  " \nSalary: " + salary);
		
		
		
	}


	
}
/*
ScreenDump

Can be found at Test.java

*/
