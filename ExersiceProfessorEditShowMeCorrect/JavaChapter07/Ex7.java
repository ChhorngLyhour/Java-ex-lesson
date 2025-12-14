/*
/======================================================================================================
(Locate the smallest element) Write a method called locateSmallest that returns the location of the 
smallest element in a 2D ArrayList. The return value is a 1D ArrayList that contains two elements. 
These two elements indicate the row and column indices of the smallest element in the 2D ArrayList.  
Write a test program that randomly generates a 3-by-4 2D ArrayList of floating-point numbers in 
range of [100.00, 200.99], and displays the location (row index and column index) of the smallest 
element in the ArrayList. 
/======================================================================================================
 */


import java.util.ArrayList;

public class Ex7 {
    public static void main(String[] args) {
//===============================================================================================
        // Create a 2D ArrayList (3 rows x 4 columns)
        ArrayList<ArrayList<Float>> matrix = new ArrayList<>();
//===============================================================================================
        // Fill the matrix with random float values (100.00 to ~200.99)
        for (int row = 0; row < 3; row++) {
            ArrayList<Float> currentRow = new ArrayList<>();
            for (int column = 0; column < 4; column++) {
                float randomValue = (float) (100.00 + Math.random() * 101.00);
                currentRow.add(randomValue);
            }
            matrix.add(currentRow);
         }
//===============================================================================================
        // Display the matrix
        for (ArrayList<Float> row : matrix) {
            for (Float value : row) {
                System.out.printf("%6.2f ", value);
            }
            System.out.println();
        }
//===============================================================================================
        // Find and display the position of the smallest value
        ArrayList<Integer> smallestPos = locateSmallest(matrix);
        System.out.println("Smallest value located at: " + smallestPos);
    }
//===============================================================================================
    // Method to find the position of the smallest element
    public static ArrayList<Integer> locateSmallest(ArrayList<ArrayList<Float>> matrix) {
        float min = matrix.get(0).get(0);// Start with the first element as the minimum
        int minRow = 0;// To store the row index of the smallest element
        int minCol = 0;// To store the column index --------------------
//===============================================================================================       
         // Go through each row and column to find the smallest number
        for (int i = 0; i < matrix.size(); i++) {
            for (int j = 0; j < matrix.get(i).size(); j++) {
                if (matrix.get(i).get(j) < min) {// Compare current value with min
                    min = matrix.get(i).get(j);// Update min
                    minRow = i; // Update row index
                    minCol = j;// Update column index
                }
            }
        }
//===============================================================================================       
        // Store the position in a list and return
        ArrayList<Integer> position = new ArrayList<>();
        position.add(minRow);
        position.add(minCol);
        return position;
    }
}
