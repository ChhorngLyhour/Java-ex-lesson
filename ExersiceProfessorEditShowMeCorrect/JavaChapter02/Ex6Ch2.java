//Remove duplicate characters of a given sentence. Make it not case-sensitive.

import java.util.Scanner;

public class Ex6Ch2 {
    public static void main(String[] args) {

    // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");

    // Create a StringBuilder for the output and with user input
        StringBuilder output = new StringBuilder(scanner.nextLine());

    // Process each character in the input string
        for (int i = 0; i < output.length(); i++) {
            char ch = output.charAt(i);
            
    // Check if the character is already in the output StringBuilder not a or A
            boolean exists = false;
            for (int j = 0; j < i; j++) {
    // Only check the part of output before the current character
                if (Character.toLowerCase(ch) == Character.toLowerCase(output.charAt(j))) {
                    exists = true;
                    break;
                }
            }
    // If the character is found, delete it from the StringBuilder
            if (exists) {
    //Deletes a character at the specified index.
                output.deleteCharAt(i);
    // the index since we removed a character
                i--; 
        }
    }
    // Output the result
         System.out.println("Processed sentence without duplicate characters: ");
         System.out.println(output); 
 }
}