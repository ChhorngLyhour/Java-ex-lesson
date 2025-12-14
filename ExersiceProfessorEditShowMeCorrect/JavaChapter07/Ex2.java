/* 
=============================================================================
Write a program to zip two ArrayLists of the same size. For example: 
Original lists: [[1, 3], [5, 7], [9, 11]] and [[2, 4], [6, 8], [10, 12, 14]] 
Zipped list: [[1, 3, 2, 4], [5, 7, 6, 8], [9, 11, 10, 12, 14]] 
=============================================================================
*/
import java.util.ArrayList;
import java.util.Arrays;

public class Ex2 {
    public static void main(String[] args) {

//=============================================================================
         // Create arrays list 2D 
        ArrayList<ArrayList<Integer>> list1 = new ArrayList<>(
            Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 3)),
                new ArrayList<>(Arrays.asList(5, 7)),
                new ArrayList<>(Arrays.asList(9, 11))
            )
        );
//=============================================================================
         // Create arrays list one more
        ArrayList<ArrayList<Integer>> list2 = new ArrayList<>();
        list2.add(new ArrayList<>(Arrays.asList(2, 3)));
        list2.add(new ArrayList<>(Arrays.asList(6, 8)));
        list2.add(new ArrayList<>(Arrays.asList(10, 12, 14)));
//=============================================================================
         // Print the resulf of original list
        System.out.println("\tOriginal List: ");
        System.out.println(list1);
        System.out.println(list2);
//=============================================================================
         // Iterate array list combint into it List1 & List2 
        ArrayList<ArrayList<Integer>> sippedList = new ArrayList<>(); // Declear Arraylist of the Zipplis
        for(int i = 0; i < list1.size(); i++){ // Iterate find index of the list1
            ArrayList<Integer> combined = new ArrayList<>(list1.get(i)); // Declear Arraylist combine & add list1 into combine
            combined.addAll(list2.get(i)); // Add all list1 with list2 into it
            sippedList.add(combined);  // zipped all list1 & list2 combination all liste 
        }
//=============================================================================
          // Display resulf after zipped liste combination bettwen L1&L2
        System.out.println("Zipped List: ");
        System.out.println(sippedList);
    }
}
