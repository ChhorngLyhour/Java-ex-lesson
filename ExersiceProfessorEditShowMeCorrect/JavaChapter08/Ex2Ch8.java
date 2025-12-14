/*
========================================================================================================
  Write a method called countChar that counts the number of times each character appears in a string. 
    The method should accept a string as a parameter and return the completed counts HashMap. Note: 
    The counting must be case-insensitive. 
========================================================================================================
 */

import java.util.HashMap;

public class Ex2Ch8 {

//======================================================================================================================================================================
  public void countChar(String inpuString){
    HashMap<Character, Integer> Charcount = new HashMap<>();
    for (int i = 0; i < inpuString.length(); i++) { // iterat of the inputstring find letter
      char word = inpuString.charAt(i);  //convert inputstring array to the indix localtion ot letter
      if (Charcount.containsKey(word)) { // chech ot the senten has the word int the senten or not
        Charcount.put(word, Charcount.get(word) + 1);// if has in the senten form word and get first one letter form senten if has of + 1 is again letter
      } else { 
        Charcount.put(word, 1);// check the word is has at of the senten ; If it doesn't exist, add it to the map with count 1
      }
    }
//======================================================================================================================================================================
    // Optional: Print result to see the counts
    System.out.println(Charcount);
  }
//======================================================================================================================================================================
  public static void main(String[] args) {
    String senten = "WelcomeBro";
    Ex2Ch8 obj = new Ex2Ch8(); // Create an object of Ex2Ch8 to call the non-static method
    obj.countChar(senten); // Call the countChar method with the input string  

  // countChar(senten);
  }
}
