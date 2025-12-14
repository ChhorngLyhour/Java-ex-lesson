public class Ex1Ch5 {
    public static void main(String[] args) {
        int[] number = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};  

        // Create an array to store the 30 random numbers
        int[] randomNumbers = new int[30];
        
        // Print 30 random numbers between 1 and 10 and store them in the array
        for (int i = 0; i < 30; i++) {
            int randomNumber = 1 + (int)(Math.random() * 10);
            randomNumbers[i] = randomNumber; // Store the random number in the array
            System.out.print(" " + randomNumber); // Print the random number
        }
        
        System.out.println(); // To separate the numbers from the next output
         
        // Count how many times each number (1-10) appeared
        int count;
        for (int i = 0; i < 10; i++) {
            count = 0; // Initialize count for each number
            
            // Check the stored random numbers in the array
            for (int j = 0; j < 30; j++) {
                if (randomNumbers[j] == number[i]) {
                    count++; // Increase count if the number matches
                }
            }

            // Print the result, singular or plural based on count
            if (count > 1) {
                System.out.println("Number " + number[i] + " occurs " + count + " times.");
            } else {
                System.out.println("Number " + number[i] + " occurs " + count + " time.");
            }
        }
    }
}
