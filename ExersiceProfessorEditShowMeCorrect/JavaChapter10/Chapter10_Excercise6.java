class Chapter10_Excercise6 {
    // A method that throws an exception if a score is negative
    static void checkScore(int score) {
        if(score < 0)
            throw new ArithmeticException("Score cannot be less than 0.");
    }

    // A method that re-throws an exception if a score is greater than 100
    static void validateScore(int score) {
        try {
            checkScore(score);
            if(score > 100)
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            else
                System.out.println("The score is valid");
        }
        catch (Exception e) {
            System.out.println("Error occurred in validateScore()");
            throw e;
        }
    }

    // Test program
    public static void main(String[] args) {
        try {
            validateScore(150);
        }
        catch (Exception e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}