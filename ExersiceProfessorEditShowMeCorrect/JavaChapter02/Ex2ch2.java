import java.util.Scanner;

public class Ex2ch2 {
    public static void main(String[] args) {
    // Create scanner to read input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your Words: ");
    //used to store text input by user
        String word = scanner.nextLine();
    //convert text to char array
        char[] character = word.toCharArray();
    //check which character are uppercase to space 
        for (int i = 0; i < word.length(); i++) {
    //check which character are uppercase to space 
            if (Character.isUpperCase(character[i])) {
                System.out.print(" " + character[i] + " ");
            }
    //check for character are lowercase none space
            else if (Character.isLowerCase(character[i])) {
                System.out.print(character[i]);
            }
        }
    }
}
