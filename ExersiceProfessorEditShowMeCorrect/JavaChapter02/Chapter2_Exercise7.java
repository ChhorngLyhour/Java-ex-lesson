//Ask the user to enter a sentence, then capitalizes the 
//first character of each word in the sentence. Note that the other letters beside 
//the first letter of each word must be in the lowercase.
import java.util.Scanner;

public class Chapter2_Exercise7 {
    public static void main(String[] str){
        Scanner input = new Scanner(System.in); 
        String sentence;
        String result = "";

        // Ask the user to enter a sentence
        System.out.print("Enter a sentence: ");    // "hELLo, hOW ARE yOu?"
        sentence = input.nextLine();
        input.close();               
        
        // Convert the sentence to lowercase
        sentence = sentence.toLowerCase();         // "hello, how are you?"

        // Capitalize the first character if it is a letter
        result += Character.toUpperCase(sentence.charAt(0));  // "H"

        // Loop through of the sentence to capitalize each word
        for(int i = 1; i < sentence.length(); i++){
            result += sentence.charAt(i); 

            if(sentence.charAt(i) == ' '){  
                result += Character.toUpperCase(sentence.charAt(i + 1));    // "Hello, How Are You?"
                i++;
            }
        }

        // Display the result
        System.out.println("Capitalized Sentence: " + result);
    }
}