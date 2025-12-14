/**********************************************************************************
 *Ask the user to enter an integer number in a range of [0, 999],                 *
 * then display the number in English. For example, 456 is four hundred fifty-six.*
 **********************************************************************************/

import java.util.Scanner;
public class Ex10Ch3 {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hey, you please inter the number: ");
        int number = scanner.nextInt(); 
        // Check if the number entered is in the valid range [0, 999]
        if(number < 1 || number > 999){
            System.out.println("Invalide number.");
        }else{
            int a = number % 10; // last digit
            int b = number / 10; // frist (tens and ones places combined)
            int c = b % 10;      // middle (Get the tens digit)
            int d = number / 100;
        String one[] = {"","One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten",
                        "Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Ninteen"};
        String ten[] = {"","Ten","Twenty","Thirty","Fourty","Fifty","Sixty","Seventy","Eighty","Ninety"};
        String h = "Hundred";
        // Check if the number is less than 20 (special case for numbers 1-19)
                        if(number < 20){
                        System.out.println(one[number]);
        // If the number is between 20 and 99
                        }else if(number >= 20 && number <= 100){
                         // Combine tens and ones place
                            System.out.println(ten[c]+" "+one[a]);
                        }else{
                         // Combine hundreds, tens, and ones places
                            System.out.println(one[d]+" "+h+" "+ten[c]+" "+one[a]);
                        }
                }        
        }
} 