//(Check Valid Password) Some websites impose certain rules for passwords. Suppose the rules are:
//• A password must have exactly 8 characters.
//• A password must consist of both digits and letters, but no spaces or special characters.
//• A password must always start with a digit.
//• A password must contain at least one uppercase letter.
//Write a program that asks the user to enter a password and displays if the password entered is valid or invalid.
// If it is invalid, let the user know why.
import java.util.Scanner;

public class Chapter2_Exercise8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean rule1 = true, rule2 = true, rule3 = true, rule4 = true;
        boolean hasDigit = false, hasLetter = false, hasUppercase = false, hasSpacialCharacter = false;

        // Ask the user to enter a password
        System.out.print("Enter a password: ");
        String password = input.nextLine();
        input.close();

        // Check if the password has exactly 8 characters
        if (password.length() != 8) {
            System.out.println("Invalid ! Password must have 8 characters.");
            rule1 = false;
        }
        
        // Check if the password consists of both digits and letters, but no spaces or special characters.
        for (int i = 0; i < password.length(); i++){
            char ch = password.charAt(i);

            if (Character.isDigit(ch))  // if contain a digit
                hasDigit = true;

            else if(Character.isLetter(ch))  // if contain a letter
                hasLetter = true;

            else  // if contain a special character
                hasSpacialCharacter = true;
        }
        if (!hasLetter || !hasDigit || hasSpacialCharacter) {
            System.out.println("Invalid ! A password must consist of both digits and letters, but no spaces or special characters.");
            rule2 = false;
        }

        // Check if a password starts with a digit.
        if (!Character.isDigit(password.charAt(0))) {
            System.out.println("Invalid ! Password must start with a digit.");
            rule3 = false;
        }

        //Check if a password contains at least one uppercase letter.
        for (int i = 0; i < password.length(); i++){
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)){  // if contain an uppercase
                hasUppercase = true;
                break;
            }
        }
        if (!hasUppercase) {
            System.out.println("Invalid ! Password must contain at least one uppercase letter.");
            rule4 = false;
        }

        // If all rules are correct, display that the password is valid
        if(rule1 && rule2 && rule3 && rule4)
            System.out.println("Valid password !");
    }
}