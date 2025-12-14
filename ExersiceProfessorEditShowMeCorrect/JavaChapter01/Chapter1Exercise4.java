//Create a variable called computerNum and set the value to 50. 
//Ask the user to enter a number. While their guess is not the same as the computerNum value, 
//tell them if their guess is too low or too high and ask them to have another guess. 
//If they enter the same value as computerNum, display the message “Well done, you took [count] attempts”.
import java.util.Scanner;

class Chapter1Exercise4 {
    public static void main(String[] args) {
        //Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Create varibles        
        int computerNum = 50; // Set the computerNum to 50
        int guess;
        int count = 0;

        do {
             //input guess number
            System.out.print("Guess the number: ");
            guess = sc.nextInt();
            count++;
            
            // Display "Too Low" if guest is less then the computerNum
            if (guess < computerNum) {
                System.out.println("Too Low");
            }
            // Display "Too High" if guest is less then the computerNum
            else if(guess > computerNum) {
                System.out.println("Too High");
            }
        } 
        while (guess != computerNum); // Loop ends when the guess is equal to computerNum

        //Display the result
        System.out.println("Well done, you took " + count + " attempts");
        
        sc.close(); // Clock the scanner object
    }    
}