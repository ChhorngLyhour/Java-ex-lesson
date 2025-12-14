//(Find numbers divisible by 5 or 6, but not both) Write a program that displays ten numbers per line,
// all the numbers from 600 to 1400 that are divisible by 5 or 6, but not both. 
//The numbers are separated by exactly one space.
class Chapter1Exercise7 {
    public static void main(String[] args){
        //Declare variables
        int number, count = 0;

        //Using loop to find numbers which are either divisible by 5 or 6, but not both.
        for( number = 600; number <= 1400; number++){
            if((number % 5 == 0 || number % 6 == 0) && !(number % 5 == 0 && number % 6 == 0 )){
                // Display the number
                System.out.printf("%-7d", number);

                count++;  // count the displayed numbers

                // Display a newline for every ten numbers
                if(count % 10 == 0){
                    System.out.println();
                }
            }
        }
    }
}
