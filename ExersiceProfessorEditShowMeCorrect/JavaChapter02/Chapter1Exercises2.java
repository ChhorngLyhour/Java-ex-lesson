//Ask the user to enter a word that contains uppercase and lowercase characters, then insert a space before every capital letter (except the first character) appears in the word.

import java.util.Scanner;

public class Chapter1Exercises2 {
    public static void main(String[] str){
        Scanner input = new Scanner(System.in);
        String result = ""; // result = empty string

        // Ask the user to enter a word
        System.out.print("Please input word have both of lower case and upper case:");
        String word = input.nextLine();

        //loop through each character in our word
        for(int i = 0; i < word.length(); i++){
            char letter = word.charAt(i);

            // Add a space to the result if the current letter is uppercase 
            // and not the first character
            if(Character.isUpperCase(letter) && i > 0){
                result += " ";
            }
            result += letter;
        }

        // Display the result
        System.out.println("Result:" + result);

        input.close();  // close the scanner object
    }
}