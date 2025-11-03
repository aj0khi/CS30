/*
Program: WordCount.java Last Date of this Revision: 3/5/2024
Purpose: Counts how many letters there are in a file
 multiples of ten.
Author: Ajmal Khidri
School: CHHS
Course: Computer Programming 30


Screendump:
Number of words: 2
Average word length: 7.0
*/
package Mastery;
import java.io.*;

public class WordCount {

    public static void main(String[] args) {
        // Declarations
        File file = new File("bank.dat");
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;

        int wordCount = 0;
        int charCount = 0;

        try {
            // Initialize file reader and buffer reader
            fileReader = new FileReader(file);
            bufferedReader = new BufferedReader(fileReader);

            int character;
            boolean isWord = false;

            // Loop through each character in the file
            while ((character = bufferedReader.read()) != -1) {
                charCount++;

                // Check if character is a letter
                if (Character.isLetter((char) character)) {
                    if (!isWord) {
                        wordCount++; // Increment word count if a new word is encountered
                        isWord = true;
                    }
                } else {
                    isWord = false;
                }
            }

            // Calculate average word length
            double averageWordLength = (double) charCount / wordCount;

            // Display results
            System.out.println("Number of words: " + wordCount);
            System.out.println("Average word length: " + averageWordLength);

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } finally {
            // Close resources in finally block
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (fileReader != null) {
                    fileReader.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}
