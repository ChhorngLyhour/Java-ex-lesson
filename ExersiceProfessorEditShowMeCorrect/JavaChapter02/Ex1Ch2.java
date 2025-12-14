//1. Convert each alphabet of a sentence (which can contain spaces and special characters)
// into its next alphabet and print the sentence. 
//Note: ignore all the character that are not a letter. Z → A, z →a.

import java.util.Scanner;
public class Ex1Ch2 {
    public static void main(String[] args){
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hey, you please inter letter: ");
        // Create a StringBuilder for the output and with user input
        StringBuilder strSB = new StringBuilder(scanner.nextLine());
        // Loop through each character
        for(int i = 0; i < strSB.length(); i ++){
            char ch = strSB.charAt(i);
        // Check if the character is a letter
            if(Character.isLetter(ch)){
                if( ch == 'A'){
        // Replace with 'A' for 'Z' 
                    strSB.setCharAt(i,'Z'); //Sets a new character at the specified index.
                }else if( ch == 'a'){
        // Replace with 'a' for 'z' 
                    strSB.setCharAt(i, 'z'); //Sets a new character at the specified index.
                }else{
         // Move to the next letter
                    strSB.setCharAt(i, (char) (ch + 1 )); // value of 'A' is 65.
                                                          //ch + 1 = 65 + 1 = 66.
                }
            }
        }    
        // Print the converted sentence
    System.out.println("This Convert sentence: "+strSB);
    }
}


