/*									
Program:						BankTest.java



Last Date of this Revision:		2024/05/14							
Purpose:						Banking with name 2 accounts and 2 different balances and different withdraw limits
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/	
package Mastery2;

import java.text.NumberFormat;

public class PersonalAccount extends Account 
{
	
	
	//creates variables that will be used in business
		public double balance;
	
	
	
	//constructor
		public PersonalAccount(String first, String last, double b) 
		{
		
			
			super(first, last);
			balance = b;
		
		
		}
	
	
	
	//withdraw method
		public void withdraw(double amount)
		{
			
			
			//checks if balance meets requirements if not will send fine
			if(balance > 500) 				
			{
					
					
				balance = balance - amount;
					
					
			}
			
				
				
			else
			{
					
					
					
				balance = balance - amount - 2;
					
				
			}

			
		}
		
		
		
	//deposit method
		public void deposit(double amount)
		{
		
			
			balance = balance + amount;
			
			
		}
	
		
	
	//return final balance
		public double getBalance()
		{
		
		
			return(balance);
		
		
		}

		
		
	//displays first name, last name and balance
		public String toString()
		{
		
		
		NumberFormat money = NumberFormat.getInstance();
		return("you have $" + money.format(balance) + " in your personal account.");
		
		
		}
	
	
}
//screen dump found on Test.java
