/*									
Program:						UEmployee.java	Faculty.java   Staff.java	UniversityTest.java	 	


Last Date of this Revision:		2024/05/14							
Purpose:						User should make a selection between creating a staff member and a faculty, then should fill out the given info needed to create said character	
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package Mastery1;

public class Staff extends UEmployee
{

	
	
	//Initializing variables
	private String jobTitle;
	
	
	
	
	//constructor 
	//adds job title which is unique for this class
	public Staff (String name, double pay, String jt) 
	{
		super(name,pay);
		jobTitle = jt;
		
		
	}
	
	
	//printing the blue variables
	public String toString() 
	{
		return(super.toString()
				+  " \nJob title: " + jobTitle
				 );
	}
	
}
/*
ScreenDump

Can be found at Test.java

*/
