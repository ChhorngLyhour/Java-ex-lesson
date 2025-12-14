public class Chapter4_Exercise10 {
    public static void main(String[] args) {
        int numBanks = 5;
        double limit = 201; // Given limit
        double[] balance = {25, 125, 175, 75, 181}; // Bank balance

        // An array that stores the loan/money that banks loan to other banks  
        double[][] loan = {
            {0, 100.5, 0, 0, 320.5}, 
            {0, 0, 40, 85, 0}, 
            {125, 0, 0, 75, 0}, 
            {125, 0, 0, 0, 0}, 
            {0, 0, 125, 0, 0}
        };

        boolean[] unsafe = new boolean[numBanks]; // all elements are initialized to false
        boolean changed;

        do {
            changed = false;

            // Calculate total assets for each bank
            for (int i = 0; i < numBanks; i++) {
                // Skip if already unsafe
                if (!unsafe[i]) { 
                    double totalAsset = balance[i];

                    // Add the loans to the total asset
                    for (int j = 0; j < numBanks; j++) {
                        totalAsset += loan[i][j];
                    }

                    // Check if a bank becomes unsafe
                    if (totalAsset < limit) { 
                        unsafe[i] = true;
                        changed = true;

                        // Remove all loans to this bank
                        for (int k = 0; k < numBanks; k++) {
                            loan[k][i] = 0;
                        }
                    }
                }
            }
        } while (changed); // Repeat until no more unsafe banks are found

        // Display unsafe banks
        System.out.print("Unsafe banks: ");
        for (int i = 0; i < numBanks; i++) {
            if (unsafe[i]) {
                System.out.print("Bank" + i + " ");
            }
        }
        System.out.println();
    }
}

