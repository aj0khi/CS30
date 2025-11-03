package SkillBuilders;
import java.io.*;
import java.util.Scanner;

public class Roster {

    public static void main(String[] args) {
        File stuNameFile;
        Scanner input = new Scanner(System.in);
        String fileName;
        String firstName, lastName;
        int numStudents;

        /* obtain file name and number of students from user */
        System.out.println("Enter file name: ");
        fileName = input.nextLine();
        System.out.println("Enter number of students: ");
        numStudents = input.nextInt();

        try {
            /* write objects */
            stuNameFile = new File(fileName);

            PrintWriter writer = new PrintWriter(stuNameFile);
            for (int i = 0; i < numStudents; i++) {
                System.out.println("Enter student's first name: ");
                firstName = input.next();
                System.out.println("Enter student's last name: ");
                lastName = input.next();

                // Write the student's information as strings to the file
                writer.println(firstName + " " + lastName);
            }

            writer.close();
            System.out.println("Data has been written to file.");

            /* read and display objects */
            Scanner fileScanner = new Scanner(stuNameFile);
            while (fileScanner.hasNextLine()) {
                // Read each line from the file, split it into first and last name, and print
                String line = fileScanner.nextLine();
                String[] parts = line.split(" ");
                System.out.println("First Name: " + parts[0] + ", Last Name: " + parts[1]);
            }

            fileScanner.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
