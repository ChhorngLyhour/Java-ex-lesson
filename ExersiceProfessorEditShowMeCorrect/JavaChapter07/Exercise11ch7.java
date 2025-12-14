import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Scanner;

public class Exercise11ch7 {

    // Method to deal 2 cards each to computer and player alternately
    static void Dealing(ArrayList<String> deck, ArrayList<String> computer, ArrayList<String> player) {
        for (int i = 0; i < 2; i++) {
            computer.add(deck.get(0));   // Add top card to computer
            deck.remove(0);              // Remove dealt card from deck
            player.add(deck.get(0));     // Add next card to player
            deck.remove(0);              // Remove dealt card from deck
        }
    }

    // Method to draw a card from the bottom of the deck into a hand
    static void DrawCard(ArrayList<String> deck, ArrayList<String> cardInHand) {
        cardInHand.add(deck.get(deck.size() - 1));  // Add last card to hand
        deck.remove(deck.size() - 1);               // Remove last card from deck
    }

    // Method to calculate the score of a given hand
    static int Scoring(ArrayList<String> cardID, ArrayList<String> cardInHand) {
        int score = 0;
        for (int i = 0; i < cardInHand.size(); i++) {
            for (int j = 0; j < 11; j++) { // Only count cards up to "10" for scoring
                if (cardInHand.get(i).contains(cardID.get(j))) {
                    score += j;  // Add index value to score
                }
            }
        }
        return score % 10; // Final score is modulo 10 (like Baccarat)
    }

    // Method to print and declare the result of the game
    static void Result(int playerScore, int computerScore) {
        System.out.println("-----====== Game Result ======-----");
        System.out.println("Your score:     " + playerScore);
        System.out.println("Computer score: " + computerScore);
        System.out.println("-----------------------------------");

        if (playerScore > computerScore) {
            System.out.println("*BOOM* YOU WON!");
        } else if (playerScore < computerScore) {
            System.out.println("*BOOM* COMPUTER WON!");
        } else {
            System.out.println("Draw!");
        }

        System.out.println("-----===========================-----\n");
    }

    public static void main(String[] args) {

        int computerScore = 0;
        int playerScore = 0;
        float chance;

        // Create list of card IDs and suits
        ArrayList<String> cardID = new ArrayList<>(
            Arrays.asList("Queen", "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "King")
        );

        ArrayList<String> cardIcon = new ArrayList<>(
            Arrays.asList("Diamonds", "Clubs", "Hearts", "Spades")
        );

        // Generate full 52-card deck
        ArrayList<String> deck = new ArrayList<>();
        for (int i = 0; i < cardID.size(); i++) {
            for (int j = 0; j < cardIcon.size(); j++) {
                deck.add(cardID.get(i) + " of " + cardIcon.get(j));
            }
        }

        // Hands for computer and player
        ArrayList<String> computer = new ArrayList<>();
        ArrayList<String> player = new ArrayList<>();

        // Shuffle the deck
        Collections.shuffle(deck);

        // Start game
        System.out.println("\n===== Welcome to the Card Game! =====");
        System.out.println("Card dealer is shuffling and dealing the cards...");
        Dealing(deck, computer, player);

        // Show face-down computer cards
        System.out.println("\n----- Computer's Cards -----");
        System.out.println("[#, #]");

        // Show player's cards
        System.out.println("\n----- Your Cards -----");
        System.out.println(player);

        // Calculate initial scores
        playerScore = Scoring(cardID, player);
        computerScore = Scoring(cardID, computer);

        // Instant win condition
        if (playerScore > 7 || computerScore > 7) {
            System.out.println("-   -   -   -   -   -   -   -   -   -   -   -   -");
            System.out.println("Game ends because someone got a boom already!");
            Result(playerScore, computerScore);
            System.out.println("Your cards: " + player);
            System.out.println("Computuer cards: " + computer);

            return; // End game
        }

        // if (playerScore > 7) {
        //     System.out.println("Your total score initially is " + playerScore);
        // }

        Scanner input = new Scanner(System.in);
        // Ask player if they want to draw another card
        System.out.print("\nDo you want to draw an additional card? [1 for yes, 0 for no]: ");
        if (input.nextInt() == 1) {
            DrawCard(deck, player);
            System.out.println("You drew: " + player.get(2));
            System.out.println("Your cards now: " + player);
        }

        input.close(); // Close scanner after input

        // Determine if computer draws a card based on its score and probability
        chance = (float) (Math.random());  // 0 or 1
        if (computerScore < 7) {
            if (computerScore == 6 && chance <= 0.1) {
                DrawCard(deck, computer);
            } else if (computerScore == 5 && chance <= 0.4) {
                DrawCard(deck, computer);
            } else if (computerScore == 4 && chance <= 0.7) {
                DrawCard(deck, computer);
            } else if (computerScore < 4) {
                DrawCard(deck, computer);
            }
            System.out.println("\nComputer decided to draw a card.");
        } else {
            System.out.println("\nComputer did not draw a card.");
        }

        // Final display of hands
        System.out.println("\n----- Final Hands -----");
        System.out.println("Your cards:     " + player);
        System.out.println("Computer cards: " + computer);

        playerScore = Scoring(cardID, player);
        computerScore = Scoring(cardID, computer);
        // Show final results
        Result(playerScore, computerScore);

        System.out.println("===== Thanks for Playing! =====\n");
    }
}
