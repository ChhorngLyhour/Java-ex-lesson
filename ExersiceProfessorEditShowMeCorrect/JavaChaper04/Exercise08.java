import java.util.Scanner;

public class Exercise08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] scores = new int[3][3];   // 3 students, 3 subjects
        int[] totalScoreStudent = new int[3];    // Total for each student
        int overallTotal = 0;   // Overall total score

        String[] subjects = {"Math", "Physics", "Chemistry"};

        // Input Scores
        for (int i = 0; i < 3; i++) {
            System.out.println("For Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                int score;

                    System.out.print("Enter score for " + subjects[j] + ": ");
                    score = scanner.nextInt();

                scores[i][j] = score; // Store each subject score
                totalScoreStudent[i] += score; // Accumulate student total
            }
            
            overallTotal += totalScoreStudent[i]; // Add student total to overall total
        }

        // Display Results
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Name               Math         Physics          Chemistry        Total");
        System.out.println("------------------------------------------------------------------------");

        for (int i = 0; i < 3; i++) {
            System.out.println("Student " + (i + 1) + "          " + scores[i][0] + "           " + scores[i][1] + "               " + scores[i][2] + "                " + totalScoreStudent[i]);
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.println("                                                      Total Score: " + overallTotal);

        scanner.close();
    }
}
