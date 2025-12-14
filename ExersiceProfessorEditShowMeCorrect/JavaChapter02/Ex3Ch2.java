     //Remove all consonants from a given sentence.

import java.util.Scanner;

public class Ex3Ch2 {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hey, you please enter sentence: ");
        
        // Create a StringBuilder for the output and with user input
        StringBuilder strSB = new StringBuilder(scanner.nextLine());
        
        // Loop through each character in the StringBuilder input
        for (int i = 0; i < strSB.length(); i++) {
            char ch = strSB.charAt(i);
            
        // Check if the character is alphabetic (a-z or A-Z)
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                char lower = Character.toLowerCase(ch);
                
        // Check if the character is a vowel
                if (lower != 'a' && lower != 'e' && lower != 'i' && lower != 'o' && lower != 'u') {
        // If it's not a vowel, remove the consonant
                    strSB.delete(i, i + 1);
                    i--; // index after deletion
                }
            }
        }
        
        // Show output for user
        System.out.println("Result: " + strSB);
    }
}
