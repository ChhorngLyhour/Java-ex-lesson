/*
==============================================================================================================
  (Occurrences of each letter) Write a program that asks the user to enter a file name and displays the 
occurrences of each letter in the file. Letters are case insensitive. 
==============================================================================================================
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter; // Added for writing text
import java.util.Scanner;

public class Ex5Ch11 {
    public static void main(String[] args) {
//=====================================================================================================================
        Scanner scanner = new Scanner(System.in);
        int[] letterCounts = new int[26]; // Array to hold counts for each letter A-Z
//=====================================================================================================================
        // Ask user for file name
        System.out.print("Enter a filename: ");
        String filename = scanner.nextLine();
//=====================================================================================================================
        try {
            // Optional: Create file and write a line (if file doesn't exist)
            FileWriter writer = new FileWriter("File.txt");
            writer.write("This is my teacher.\n");
            writer.close();
//=====================================================================================================================
            FileReader fr = new FileReader(filename);//opens a file for reading characters.
            BufferedReader reader = new BufferedReader(fr);
//=====================================================================================================================
            // Read the file character by character
            int ch;
            while ((ch = reader.read()) != -1) {
                if (Character.isLetter(ch)) {
                    ch = Character.toUpperCase(ch); // Convert to uppercase to make case insensitive
                    letterCounts[ch - 'A']++; // Increment the count for the corresponding letter
                }
            }
//=====================================================================================================================
            reader.close(); // Close reader after reading
//=====================================================================================================================
            System.out.println("File read successfully.");
//=====================================================================================================================
            // Display the count for each letter
            for (int i = 0; i < 26; i++) {
                char letter = (char) ('A' + i); //'A' + 0 → 'A' (char code 65)
                System.out.println("Number of " + letter + "s: " + letterCounts[i]);//letterCounts[0] → count of 'A',letterCounts[1] → count of 'B'
            }
//=====================================================================================================================
        } catch (Exception e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
 