

/*									
Program:							BreakAPlate.java		




Last Date of this Revision:		2024/05/14						
Purpose:						Game the user can play by pressing a button and depending on how many of 3 plates break the user will get a prize
								The program should also display the prize as an output
Author:							Ajmal Khidri		
School:							CHHS		
Course:							CS30		
*/		

package Mastery;



import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

public class BreakAPlate 
{
	
	

	private JFrame frame;


	public static void main(String[] args)
	{
		
		
		EventQueue.invokeLater(new Runnable() 
		{
			
			
			public void run() 
			{
				
				try 
				{
					
					BreakAPlate window = new BreakAPlate();
					window.frame.setVisible(true);
				} 
				catch (Exception e) 
				{
				
					
					e.printStackTrace();
					
					
				}
		
			}
		
		});
	
	}

	/**
	 * Create the application.
	 */
	public BreakAPlate() 
	{
		
		
		initialize();
		
		
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() 
	{
		//initialize photots 
		
		
		ImageIcon platesThreeBroken = new ImageIcon("C:\\Users\\16364001\\git\\cs30-fall-2023-boudyattia\\Chapter10\\src\\Photos\\plates_all_broken.gif");
		ImageIcon platesTwoBroken = new ImageIcon("C:\\Users\\16364001\\git\\cs30-fall-2023-boudyattia\\Chapter10\\src\\Photos\\plates_two_broken.gif");
		ImageIcon plates = new ImageIcon("C:\\Users\\16364001\\git\\cs30-fall-2023-boudyattia\\Chapter10\\src\\Photos\\plates.gif");
		ImageIcon sticker = new ImageIcon("C:\\Users\\16364001\\git\\cs30-fall-2023-boudyattia\\Chapter10\\src\\Photos\\sticker.gif");
		ImageIcon tiger = new ImageIcon("C:\\Users\\16364001\\git\\cs30-fall-2023-boudyattia\\Chapter10\\src\\Photos\\tiger_plush.gif");
		
		
		//frame which letrs me place anything anywhere I want
		
		
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		
		
		
		//Display used for outputting images 
		
		
		JLabel ds = new JLabel("");
		ds.setBounds(76, 32, 316, 137);
		frame.getContentPane().add(ds);
		
		
		
	
		
		//displays plates on JLable
		
		
		ds.setIcon(plates);
		
		
		
		
		//Jlable prize text and image displays 
		
			//photo
			JLabel ds2 = new JLabel("");
			ds2.setBounds(10, 180, 111, 70);
			frame.getContentPane().add(ds2);
			
			//text
			JLabel ds2Text = new JLabel("");
			ds2Text.setBounds(10, 167, 122, 14);
			frame.getContentPane().add(ds2Text);
		
		
		
		
		//button where game will be started
		
		JButton actionButton = new JButton("Play!");
		actionButton.setFont(new Font("Arial Black", Font.PLAIN, 31));
		actionButton.setBackground(new Color(166, 208, 206));
		actionButton.setForeground(new Color(255, 255, 255));
		actionButton.addActionListener(new ActionListener() 
		{
			
			//action
			public void actionPerformed(ActionEvent e) 
			{
				
				
				
				//random number gen
				  int min = 1;
			        int max = 3;
			        int randomInRange = min + (int) (Math.random() * (max - min + 1));
				
			        
			    //case 1
				if(randomInRange == 1) 
				{
					//displays 3 plates on screen
					ds.setIcon(plates);
					
					//prize
						
					
						//text
							ds2Text.setText("No prize won :(");
					
					
				}
				
				
				//case 2
				else if(randomInRange == 2)
				{
					//displays 3 plates broken on screen
					ds.setIcon(platesThreeBroken);
					
					
					//prize
					
					
						//text
						ds2Text.setText("Winner Prize: Tiger");
					
						//image
						ds2.setIcon(tiger);
					
				}
				
				
				//case 3
				else if(randomInRange == 3)
				{
					//displays 2 plates broken on screen
					ds.setIcon(platesTwoBroken);
					
					//prize
					
					
						//text
						ds2Text.setText("Winner Prize: Sticker");
					
						//image
						ds2.setIcon(sticker);
					
				}
				
				
				
				
			}
		});
		actionButton.setBounds(292, 180, 132, 70);
		frame.getContentPane().add(actionButton);
		
	
	
		
		
		
	}
}
