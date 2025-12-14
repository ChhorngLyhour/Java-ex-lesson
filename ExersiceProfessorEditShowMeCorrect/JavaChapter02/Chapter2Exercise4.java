//Ask the user to enter a word and check if it is a palindrome (if it can be read backwards the same way).
//Make it not case-sensitive.
import java.util.Scanner;

public class Chapter2Exercise4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user to enter a word
        System.out.print("Input Your Word: ");
        String word = input.nextLine();

        input.close();  // close the scanner object

        String reverse = ""; //create a variable to store the reversed word

        //Reverse the word and store the result in the reverse variable
        for (int i = word.length() - 1; i >= 0; i--) { // loop through the word
                                                       // started from last character
                                                       // to first character
            reverse += word.charAt(i);
        }

        // Check if the word is a palindrome
        if (word.equalsIgnoreCase(reverse)) {
            System.out.print("The Word: " + word + " is a palindrome word");
        } 
        else {
            System.out.print("The Word: " + word + " is not a palindrome word");
        }
    }
}
