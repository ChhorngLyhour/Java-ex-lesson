/*
=================================================================================================
Write a method called removeInt that will accept an integer and an ArrayList, then remove all the 
occurrences of the integer from the ArrayList.
=================================================================================================
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Ex4 {
//=====================================================================================
    // Method to remove all occurrences of a given number from the ArrayList
    public static void removeInt(int num,ArrayList<Integer> arrayList){
         // Loop through the list
        for(int i = 0; i < arrayList.size(); i++){
            // If the current element equals the number to remove
            if(arrayList.get(i).equals(num)){
                 // Remove the element
                arrayList.remove(i);
                i--;// Move back one index to check the new element at this position
            }
        }
    }
//=====================================================================================
    public static void main(String[] args){
        ArrayList<Integer> array = new ArrayList<>(
            Arrays.asList(1, 2, 3, 4, 5, 6, 4, 1)
        );
        int numwantremove = 4;
        removeInt(numwantremove, array);
        removeInt(1, array);
        System.out.println(array);
    }
//=====================================================================================
}
