class Chapter1Exercise9 {
    public static void main(String[] args) {
        float sum = 0;

        // Calculate the sum
        for (int i = 1; i <= 624; i++) {
            sum += 1 / (Math.sqrt(i) + Math.sqrt(i + 1));
        }

        // Display the result
        System.out.printf("Summation is: %.2f", sum); // round to 2 decimal places
    }
}
