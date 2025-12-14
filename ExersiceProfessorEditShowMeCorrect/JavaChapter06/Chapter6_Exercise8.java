// Write a method called displayLeaders that accepts an integer array of any size, then prints all the 
// LEADERS. An element is a leader if it is greater than all the elements to its right side. And the 
// rightmost element is always a leader. Write a test program that randomly generate an array of 20 
// integers and displays the leaders. 

class Chapter6_Exercise8 {
    static void displayLeaders(int... numbers) {
        // The last number is always a leader
        int leader = numbers[numbers.length - 1];

        // Display the first leader
        System.out.print(leader + " ");
        
        // Loop from the second last element to find all the leaders
        for (int i = numbers.length - 2; i >= 0; i--) {
            // If the current element is larger than current leader
            if(numbers[i] > leader) {  
                // Display the leader
                System.out.print(numbers[i] + " ");

                // Update the current leader
                leader = numbers[i];
            }
        }
    }

    public static void main(String[] args) {
        // Display the numbers
        System.out.println("100, 60, 80, 10, 12");

        // Display the Result
        System.out.print("The Leaders number are: ");
        displayLeaders(100, 60, 80, 10, 12);
    }
}