/*									
Program:						BankTest.java



Last Date of this Revision:		December  11 2023							
Purpose:						Banking with name 2 accounts and 2 different balances and different withdraw limits
Author:							Abdelrahman Attia		
School:							CHHS		
Course:							CS30		
*/	


package Mastery2;

import java.util.Scanner;

public class Test 
{

	public static void main(String[] args) 
	{
		
		//scanner
		Scanner input = new Scanner(System.in); 
		
		
		
		//Variables
		String fn;	
		String ln;
		
		double pBalance;
		double bBalance;
		
		
		
		
		
		//enter fn and ln
		
		System.out.print("Enter first name: ");
		fn = input.next();
		
		
		System.out.println("");
		
		
		System.out.print("Enter last name: ");
		ln = input.next();
		
		
		
		
		
		
		
		//gets balance
		
		System.out.println("");
		System.out.println("Wlecome " + fn + " " + ln);

		System.out.println("Please Enter your Balance for your Personal Account: ");
		pBalance = input.nextDouble();
		
		System.out.println("Please Enter your Balance for your Business Account: ");
		bBalance = input.nextDouble();
		
		
		
		
		
		
		//creates the accounts
		
			PersonalAccount PA = new PersonalAccount(fn, ln, pBalance);
			//System.out.println(PA.getBalance());

			BuisnessAccount BA = new BuisnessAccount(fn, ln, bBalance);
			//System.out.println(BA.getBalance());

		
			
			//how to create
			//[ACCT TYPE] [PA OR BA] = new [ACCT TYPE](fn, ln, [balance variable based on type]);
			
			
			
			
		
		
		
		//first will make selection for personal account
		
			
			int selectionP;
		
			
			//display selections possible
			System.out.println("");
			System.out.println(fn + " " + ln + "'s Personal account");
			System.out.println("Would you like to deposit(1) or withdarw(2) or skip (SPACE)");
			selectionP = input.nextInt();
		
			
			
		
				//deposit
				if(selectionP == 1)
					{
					//variable
					double depositValue;
			
			
					//asks for amount
					System.out.println("");
					System.out.println("How much would you like to deposit in " + fn + "'s Personal account");
					depositValue = input.nextDouble();
			
			
					//method in class to deposit
					PA.deposit(depositValue);
			
					}
		
				//withdraw
				else if(selectionP == 2)
				{
					//variable
					double withdrawValue;
		
		
					//asks for amount
					System.out.println("");
					System.out.println("How much would you like to withdraw in " + fn + "'s Personal account");
					withdrawValue = input.nextDouble();
		
		
					//method in class to withdraw
					PA.withdraw(withdrawValue);
				}
		
		
		
				//else aka skip
				else
					System.out.println("");
				
		
		
		
				
				
				
				
				
				
		
		//Last is business account
		int selectionB;

		
		//display selections possible
		System.out.println("");
		System.out.println("Business account");
		System.out.println("Would you like to deposit(1) or withdraw(2) or skip (SPACE)");
		selectionB = input.nextInt();
		
		
		//deposit
		if(selectionB == 1)
		{
			//variable
				double depositValue;
			
		
			//asks for amount
				System.out.println("");
				System.out.println("How much would you like to deposit in " + fn + "'s Business account");
				depositValue = input.nextDouble();
		
		
			//method in class to deposit
				BA.deposit(depositValue);
		
		}
		
		//withdraw
		else if(selectionB == 2)
		{
			//variable
				double withdrawValue;
		
				
			//asks for amount
				System.out.println("");
				System.out.println("How much would you like to withdraw in " + fn + "'s Business account");
				withdrawValue = input.nextDouble();
		
		
			//method in class to withdraw
				BA.withdraw(withdrawValue);
		}
		
		//else aka skip
		else
			System.out.println("");
				
		

		//final display
		System.out.println(PA.toString());
		System.out.println(BA.toString());
	
	}

}
/* Screen Dump

 
 
Enter first name: Aj

Enter last name: Khidri

Welcome Aj Khidri
Please Enter your Balance for your Personal Account: 
1000
Please Enter your Balance for your Business Account: 
5000

Personal account
Would you like to deposit(1) or withdraw(2) or skip (SPACE)
1

How much would you like to deposit in Aj's Personal account
100

Business account
Would you like to deposit(1) or withdraw(2) or skip (SPACE)
2

How much would you like to withdraw in Aj's Business account
500
you have $1,100 in your personal account.
you have $4,500 in your business account.

*/
