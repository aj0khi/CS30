/*									
Program:						BankTest.java



Last Date of this Revision:		2024/05/14							
Purpose:						Banking with name 2 accounts and 2 different balances and different withdraw limits
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package Mastery2;


public abstract class Account 
{
	
	
	//creates variables that will be used in both business and personal accounts
		private String fn;
		private String ln;
	
	
	
	//constructor
		public Account(String first, String last)
		{
		
		
			fn = first;
			ln = last;
		
		
		} 
	

	
	//displays first name and last name
		public String toString()
		{
		
		
			return("your name is " + fn + " " + ln);
		
		
		}
	
	
}
//screen dump found on Test.java
