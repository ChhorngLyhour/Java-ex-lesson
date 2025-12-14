//Create a program that generates 30 random numbers in a range of [1, 10] and find the frequency of 
//each number. Here is a sample run: 
//Array: 10, 8, 10, 1, 1, 2, 6, 5, 7, …… 
//10 occurs 2 times 
//8 occurs 1 time 
//… 
//Please notice the s that add to the word “time” when the number is plural.

import java.util.Arrays;

public class Chapter5_Exercise1 {
    public static void main(String[] args) {
        int[] array = new int[30];
        int[] counts = new int[11]; 
        
        // Generate 30 random integer numbers in range [1, 10] 
        // and store them our array
        for (int i = 0; i < 30; i++) {
            array[i] = (int)(Math.random() * 10) + 1;
        }

        // Display the array
        System.out.println("Array: " + Arrays.toString(array));

        // Count the occurance of each number
        for (int i = 0; i < 30; i++) {
            counts[array[i]]++;
        }
        
        // Display the result
        for(int i = 1; i <= 10; i++)
            if(counts[i] > 0)
                System.out.println(i + " occurs: " + counts[i] + ((counts[i] > 1) ? " times" : " time") );
    }
}