
/*
Program: WordCount.java Last Date of this Revision: 3/5/2024
Purpose: Find and replaces a word or multiple words in a file with something you choose
 multiples of ten.
Author: Ajmal Khidri
School: CHHS
Course: Computer Programming 30


Screendump:
Enter the file name: 
bank.dat
Enter the text you want to search: 
monkey
Enter the text you want to replace with: 
you got
Replacement done!
*/

package Mastery;
import java.io.*;
import java.util.Scanner;

public class FindAndReplace {

    public static void main(String[] args) {

        // Declarations
        File textFile;
        File newFile;
        String fileName, searchText, replaceText;
        Scanner input = new Scanner(System.in);
        FileReader in;
        FileWriter out;
        BufferedReader readFile;
        BufferedWriter writeFile;
        String lineOfText;
        
        // Prompt user for file name, search text, and replace text
        System.out.println("Enter the file name: ");
        fileName = input.nextLine();

        System.out.println("Enter the text you want to search: ");
        searchText = input.nextLine();

        System.out.println("Enter the text you want to replace with: ");
        replaceText = input.nextLine();

        try {
            // Read each line of text from the file, make replacement, and write line to new file
            textFile = new File(fileName);
            newFile = new File(fileName.replace(".", "_new."));

            in = new FileReader(textFile);
            readFile = new BufferedReader(in);

            out = new FileWriter(newFile);
            writeFile = new BufferedWriter(out);

            while ((lineOfText = readFile.readLine()) != null) {
                lineOfText = lineOfText.replace(searchText, replaceText);
                writeFile.write(lineOfText);
                writeFile.newLine();
            }

            System.out.println("Replacement done!");
            
            // Closing resources
            writeFile.close();
            out.close();
            readFile.close();
            in.close();
            
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading/writing file: " + e.getMessage());
        }
    }
}
