public class Chapter10_Excercise5 {

    // Method that throws an exception if a string contains any numbers
    static void checkString(String str){

        // Loop through the whole string
        for (char ch : str.toCharArray()) {
            // Throw an exception if the character is a number
            if (Character.isDigit(ch))
                throw new IllegalArgumentException("String contains numbers.");
        }
        System.out.println("String is valid (no numbers).");
    }

    public static void main(String[] args) {
        try {
            checkString("Hello1"); 
        } 
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
