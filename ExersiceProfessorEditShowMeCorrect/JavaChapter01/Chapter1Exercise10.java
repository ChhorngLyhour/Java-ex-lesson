//(Perfect number) A positive integer is called a perfect number if it is equal to the sum of all of its positive divisors, excluding itself. 
//For example, 6 is the first perfect number, because 6 = 3 + 2 + 1. The next is 28 = 14 + 7 + 4 + 2 + 1. There are four perfect numbers less than 10000. 
//Write a program to find these four numbers.
class Chapter1Exercise10 {
    public static void main(String[] args) {
        System.out.println("Perfect numbers less than 10,000 are:");

        // Loop through numbers from 1 to 10000
        for (int number = 6; number < 10000; number++) {
            int sum = 0;

            // Find all divisors of the number (excluding itself)
            for (int i = 1; i < number; i++) {
                // Check if i is the divisor of number
                if (number % i == 0) {
                    sum += i;   // add the divisor to sum
                }
            }

            // Check if the sum of the divisors is equal to the number itself
            if (sum == number) {
                System.out.println(number); // Display the perfect number
            }
        }
    }
}
