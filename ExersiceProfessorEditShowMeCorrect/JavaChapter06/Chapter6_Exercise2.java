// (Even palindromes) A palindrome is a word, number, or other sequence of characters which reads 
// the same backward as forward. Write a method called generateEvenNumeralPalindrome that 
// asks the user how many even palindromes they want, then returns an array that contains those 
// palindromes. Write a test program as below: 
 
// Enter the number of even palindromes:  10    Enter 
// 0    2    4    6    8    22    44    66    88    202

import java.util.Scanner;

public class Chapter6_Exercise2 {
    // Method to check if a number is both even and a palindrome
    static boolean isPalindrome(int number) {
        // Convert the number into string builder
        StringBuilder strBD = new StringBuilder(number + "");

        // return true if the number is a palindrome, otherwise return false
        return (number + "").equals(strBD.reverse().toString());
    }

    static int[] generateEvenNumeralPalindrome(int number){
        int[] evenPalindromes = new int[number]; // Array to store even palindromes

        int count = 0; // Count of found palindromes
        int evenPalindrome = 0; // The first even palindrome

        // Find the even palindromes
        while (count < number){
            if (isPalindrome(evenPalindrome)){
                evenPalindromes[count++] = evenPalindrome;
            }
            evenPalindrome += 2;   // because only even
        }

        return evenPalindromes;   // Return the array
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user to enter the number of even palindromes
        System.out.print("Enter the number of even palindromes: ");
        int number = input.nextInt();
        input.close();

        // Call the method        
        int[] array = generateEvenNumeralPalindrome(number);

        // Display the even palindromes
        System.out.print("Even Palindromes: ");
        for (int i = 0; i < number; i++)
            System.out.print(array[i] + " ");
    }
}
