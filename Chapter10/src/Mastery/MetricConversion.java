

/*									
Program:							MetricConversion.java		



Last Date of this Revision:		2024/05/14						
Purpose:						Have a user input a value and the type of conversion they would like and the program should convert it to the desired unit	
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/									
	


package Mastery;

import java.awt.EventQueue;


import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

public class MetricConversion 

{
	
	
	
	
	DecimalFormat dc = new DecimalFormat("0.00");
	

	private JFrame frame;
	private JTextField txt;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) 
	
	
	{
		
		
		
		EventQueue.invokeLater(new Runnable() 
		
		
		{
			
			
			
			public void run()

			
			{
				
				
				try 
				{
					
					
					
					
					MetricConversion window = new MetricConversion();
					window.frame.setVisible(true);
					
				} catch (Exception e) 
				
				
				{
					
					
					
					e.printStackTrace();
					
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public MetricConversion() 
	{
		
		initialize();
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() 
	{
		
		
		
		//Frame
		
		
		frame = new JFrame();
		frame.getContentPane().setForeground(new Color(0, 0, 0));
		frame.getContentPane().setBackground(new Color(156, 136, 103));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		
		
		// Question text for niput
		
		
		JLabel Label = new JLabel("Select a conversion type:");
		Label.setForeground(new Color(255, 255, 255));
		Label.setBackground(new Color(240, 240, 240));
		Label.setFont(new Font("Tahoma", Font.PLAIN, 20));
		Label.setBounds(31, 35, 434, 50);
		frame.getContentPane().add(Label);
		
		
		
		//INPUT***** where selection of conversion is made
		
		
		JComboBox cB = new JComboBox();
		cB.setModel(new DefaultComboBoxModel(new String[] {"Inches to Centimeters", "Feet to Meters", "Gallon to Liters", "Pound to Kilograms"}));
		cB.setBackground(new Color(190, 177, 156));
		cB.setForeground(new Color(255, 255, 255));
		cB.setFont(new Font("Tahoma", Font.PLAIN, 18));
		cB.setBounds(31, 83, 358, 50);
		frame.getContentPane().add(cB);
		txt = new JTextField();
		
		
		
		// Question text for second input
		
		
		txt.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txt.setForeground(new Color(255, 255, 255));
		txt.setBackground(new Color(190, 177, 156));
		txt.setText("Enter Value");
		txt.setBounds(31, 140, 358, 49);
		frame.getContentPane().add(txt);
		txt.setColumns(10);
		
		
		
		//OUTPUT***** Displays value 
		
		
		JLabel Ds = new JLabel("");
		Ds.setForeground(new Color(255, 255, 255));
		Ds.setFont(new Font("Tahoma", Font.PLAIN, 20));
		Ds.setBounds(33, 200, 280, 50);
		frame.getContentPane().add(Ds);
		
		
		
		//Button that runs application when values are entered
		
		
		JButton enter = new JButton("ENTER");
		enter.addActionListener(new ActionListener() 
		
		{
			public void actionPerformed(ActionEvent e) 
			{
				
				//get text
				String input = txt.getText();

				
				//text into double value that can be used in math
				double value = Double.parseDouble(input);
				
				double output = 0;
				
				
				
				//If statement is where selection is made
				
				
				
					//Selects the option 1
				
					if(cB.getSelectedItem().equals("Inches to Centimeters")) 
					{
					
						//Conversion
						output = value * 2.54;
					
						//Displays the output
						Ds.setText(dc.format(output) + "cm"); 
					 
						
					}
				
				
					//selection option 2
					
					else if(cB.getSelectedItem().equals("Feet to Meters")) 
					{
						
						//Conversion
						output = value * 0.3048;
					
						//Displays the output
						Ds.setText(dc.format(output) + "m"); 
						
						
					}
				
				
					//selection option 3
				
					else if(cB.getSelectedItem().equals("Gallon to Liters"))
					{
					
						//Conversion
						output = value * 3.78541;	
					
						//Displays the output
						Ds.setText(dc.format(output) + "L"); 
						
						
					}
				
				
					//selection option 4
				
					else if  (cB.getSelectedItem().equals("Pound to Kilograms"))
					{
					
						//Conversion
						output = value * 0.453592;
				
						//Displays the output
						Ds.setText(dc.format(output) + "Kg"); 
		
						
					}
				
				
					
					else
					{
					 
					
					//no option is picked, which is not possible
					
					
					}
				
			}
		});
		enter.setForeground(new Color(255, 255, 255));
		enter.setBackground(new Color(190, 177, 156));
		enter.setBounds(305, 200, 84, 50);
		frame.getContentPane().add(enter);
		
		
	}
}
