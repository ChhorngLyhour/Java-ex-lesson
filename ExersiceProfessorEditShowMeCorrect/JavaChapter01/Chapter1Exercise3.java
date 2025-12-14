//Ask the user to enter a number and then enter another number. 
//Add these two numbers together and then ask if they want to add another number. 
//If they enter ‘y’, ask them to enter another number and keep adding numbers until they do not answer ‘y’. 
//Once the loop has stopped, display the total.
import java.util.Scanner; // Import Scanner class

class Chapter1Exercise3 {
    public static void main(String[] args) {
        // Create a scanner object
        Scanner input = new Scanner(System.in);

        // Declares variables
        int num1, num2, sum;
        char userChoice;

        // Ask user to input the first two numbers      
        System.out.print("Please enter a number: ");
        num1 = input.nextInt();

        System.out.print("Please enter second number: ");
        num2 = input.nextInt();

        // Sum the two number together
        sum = num1 + num2;

        // Ask the user if they want to enter another number
        do {
            System.out.print("\nWould you like to enter another number? (y or n?): ");
            userChoice = input.next().charAt(0); 

            // If user enters 'Y' or 'y', let the user enter another number
            if ( userChoice == 'Y' || userChoice == 'y') {
                System.out.print("Please enter another number: ");
                num1 = input.nextInt();  

                sum += num1;  // Add the number to the sum
            }
        } 
        while (userChoice == 'Y' || userChoice == 'y');  // Continue the loop if the userChoice is 'Y' or 'y'

        // Display the sum
        System.out.println("\nThe total result is: " + sum);
        input.close();  // Close the scanner
    }
}