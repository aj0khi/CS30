/*									
Program:						UEmployee.java	Faculty.java   Staff.java	UniversityTest.java	 	


Last Date of this Revision:		2024/05/14							
Purpose:						User should make a selection between creating a staff member and a faculty, then should fill out the given info needed to create said character	
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package Mastery1;

public class Faculty extends UEmployee
{

	
	
	//Initializing variables
	private String departmentName;
			
			
	
	
	//constructor 
	//adds department name which is unique for this class
	public Faculty (String name, double pay, String dName) 
	{
		super(name,pay);
		departmentName = dName;
		
		
	}
	
	
	//printing the blue variables
	public String toString()
	{
		return(super.toString()
				+  " \nDepartment: " +departmentName
				 );
	}
	
}
/*
ScreenDump

Can be found at Test.java

*/
