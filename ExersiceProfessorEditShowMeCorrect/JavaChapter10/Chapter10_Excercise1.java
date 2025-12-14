/* 1. Ask the user to input a string and an index. Display the character at the specified index. Handle:
- if the index is out of range.
- if the index is not an integer. */

import java.util.InputMismatchException;
import java.util.Scanner;

class Chapter10_Excercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter a string
        System.out.print("Enter a string: ");
        String userString = scanner.nextLine();

        try {
            // Ask the user to enter an index
            System.out.print("Enter an index: ");
            int userIndex = scanner.nextInt();

            try {
                // Display the character at index in the word
                System.out.printf("Char at index %d is %c\n",userIndex, userString.charAt(userIndex));
            }
            catch (IndexOutOfBoundsException e){ // case where the index is out of bounds
                System.out.println(e.getMessage());
            }
        }
        catch (InputMismatchException e){ // in case user input something else then integer
            System.out.println("Invalid! Please enter an integer!");
        }

        scanner.close();
    }
}