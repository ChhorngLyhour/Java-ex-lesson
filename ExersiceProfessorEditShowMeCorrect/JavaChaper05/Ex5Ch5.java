//(Game: scissor, rock, paper) Write a program that plays the popular scissor-rock-paper game. (A 
// scissor can cut a paper, a rock can knock a scissor, and a paper can wrap a rock.) The program 
// randomly generates a number 0, 1, or 2 representing scissor, rock, and paper. The program asks the 
// user to enter a number 0, 1, or 2 and displays a message indicating whether the user or the computer 
// wins, loses, or draws. Here are sample runs:
// scissor(0),rock(1),paper(2): 1 Enter
//The computer is scissor,you are rock. you won

import java.util.Scanner;
public class Ex5Ch5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
    
        while(true){
        String[] RSP = {"Rock", "Scissor", "Paper"};
        System.out.print("Choice number: 0. Rock, 1. Scissor, 2. Paper\n:");
        int number = scanner.nextInt();
        System.out.print("You Choice " + RSP[number]);

        int random = (int)(Math.random() * 3);
        System.out.print("\nMachine random " + RSP[random]);

        if(number == random){
            System.out.println("\nThe game was a tie!");
        }else if(number == 0 && random == 1 || number == 1 && random == 2 || number == 2 && random == 0){
            System.out.println("\nYou win! you're amazing");
        }else {
            System.out.println("\nYou lose! you're noob ");
        }
    }
  }
}
