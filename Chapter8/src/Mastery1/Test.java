/*									
Program:						UEmployee.java	Faculty.java   Staff.java	UniversityTest.java	 	



Last Date of this Revision:		November 15 2012							
Purpose:						User should make a selection between creating a staff member and a faculty, then should fill out the given info needed to create said character	
Author:							Abdelrahman Attia		
School:							CHHS		
Course:							CS30		
*/	

package Mastery1;

import java.util.Scanner;

public class Test 
{
	
	//assign method 		Takes user input and assigns values
	public static UEmployee assignEmployee()
	{
		
		
		
		//scanner
		
		Scanner input = new Scanner(System.in); 
		int selection;
		
		
		
		
		//selection
		
		System.out.println("Please make a selection: ");
		System.out.println("1. Create staff member\n2. Create faculty member");
		selection = input.nextInt();
		
		
		
		
		
		//selection one (Staff)
		
		
		if(selection == 1)
		{
			//Initialize Data
			
			String fullName;
			
			Double salary;
			
			String jobTitle;
		
			//Ask for Data
			
			System.out.println("Please enter Your Full name: ");
			fullName = input.next();
			System.out.println("Please Enter " + fullName + "'s Salary: ");
			salary = input.nextDouble();
			System.out.println("Please Enter " + fullName + "'s Job Title: ");
			jobTitle = input.next();
			
			
			//returns three variables 
			return (new Staff(fullName, salary, jobTitle));
			
		}
		
		
		
		
		//selection two (Faculty)
		
		else
		{
			//Initialize Data
			
			String fullName;
			
			Double salary;
			
			String deptName;
		
			//Ask for Data
			
			System.out.println("Please enter Your Full name: ");
			fullName = input.next();
			System.out.println("Please Enter " + fullName + "'s Salary: ");
			salary = input.nextDouble();
			System.out.println("Please Enter " + fullName + "'s department name: ");
			deptName = input.next();
			
			
			//returns three variables 
			return (new Faculty(fullName, salary, deptName));
			
		}
		
		
		
		
	}

	
	//main method 
	public static void main(String[] args) 
	{
		
		
	//Assigns using method
		
		//creates first employee
				UEmployee emp1 = assignEmployee();
				System.out.println("");
				System.out.println(emp1);
		
		//creates second employee
				UEmployee emp2 = assignEmployee();
				System.out.println("");
				System.out.println(emp2);
				
		//creates third employee
				UEmployee emp3 = assignEmployee();
				System.out.println("");
				System.out.println(emp3);
		
	}

	
}
/*
ScreenDump

Please make a selection: 
1. Create staff member
2. Create faculty member

			1
			
			
Please enter Your Full name: 

aj


Please Enter boudy's Salary: 

200000


Please Enter boudy's Job Title: 

the goat



Name: aj
Salary: 200000.0 
Job title: the goat



Please make a selection: 
1. Create staff member
2. Create faculty member

1


Please enter Your Full name: 

nathan


Please Enter Omar's Salary: 

10


Please Enter Omar's Job Title: 

bum


Name: nathan		
Salary: 10.0 
Job title: bum



Please make a selection: 
1. Create staff member
2. Create faculty member

1


Please enter Your Full name: 

preet


Please Enter mo's Salary: 

1000000000


Please Enter mo's Job Title: 

rich guy


Name: preet
Salary: 1.0E9 
Job title: rich guy

*/
