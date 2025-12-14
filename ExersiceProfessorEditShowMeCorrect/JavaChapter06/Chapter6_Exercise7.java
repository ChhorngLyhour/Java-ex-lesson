// Write a method that takes in a 2D array of numbers and find the value of the second largest number 
// stored in that array. Use the following header:   
// public static int secondLargest(int[][] array2D) 

import java.util.Arrays;

public class Chapter6_Exercise7 {

    static int largest(int[][] array2D) {
        // Assume that the largest is the first element
        int largest = array2D[0][0];

        // Loop through the whole array to find the largest
        for (int i = 0; i < array2D.length; i++) {
            for (int j = 0; j < array2D[i].length; j++) {
                // Update the largest if the current element is larger
                if (array2D[i][j] > largest) {
                    largest = array2D[i][j];
                }
            }
        }

        return largest; // Return the largest value found
    }

    public static void main(String[] args){
        int array[][] = new int[3][4];

        // Randomly generate a 2D array if size 3 x 4
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                // Generate number in range [0, 9]
                array[i][j] = (int)(Math.random() * 10);  

            }
        }

        // Display the array
        System.out.println(Arrays.deepToString(array));

        // Call the method    
        int largest = largest(array);

        // Display the largest number
        System.out.println("Maximum number is: " + largest);
    }
}