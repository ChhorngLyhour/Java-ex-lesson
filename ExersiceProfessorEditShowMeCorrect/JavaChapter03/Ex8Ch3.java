/*********************************************************************************
*  (Game: locker puzzle) There are 50 lockers and 50 players.                   *
*  When the game starts, all the lockers are closed. As the players             *
*  enter the building, the first player (P1) has to open every locker.          *
*  Then the second player (P2) begins with the second locker (L2),              *
*  and has to close every other locker (L2 to L50). Player P3 begins with       *
*  the third locker (L3) and has to change (closes the locker if it was open,   *
*  and open it if it was closed) every third locker (L3, L6, …).                *
*  Player P4 begins with locker L4 and changes every fourth locker              *
*  (L4, L8, …), and so on, until Player P50 changes L50.Write a program         *
*  to display all open locker numbers and the total number of open lockers       *
*  when the game ends. Hint: Use an array of 50 bool elements, each of which     *
*  indicates whether a locker is open (true) or closed (false).                  *                                                                            *
*********************************************************************************/

public class Ex8Ch3 {

    public static void main(String[] args) {
        
        boolean[] lockers = new boolean[50];

        // loop plyer 1 to 50, outer loop
        for (int player = 1; player < lockers.length; player++) {//start 1 player

            // loop to find true or false, close or open locker
            for (int j = player - 1; j < lockers.length; j = j + player) {
                // if open = close
                if (lockers[j] == true) {
                    // close
                    lockers[j] = false;
                }
                // if close = open
                else {
                    // open
                    lockers[j] = true; 
                }
            }
        }

        // This prints all the open lockers.
        int opencount = 0;
        for (int i = 0; i < lockers.length; i++) {
              // count the true
            if (lockers[i] == true) {  // If the locker is open
            //i + 1 because arrays are zero-indexed, but the lockers are numbered from 1
                System.out.println("Locker " + (i + 1) + " Open");
                opencount++;
            }
        }
        System.out.println("Total open lockers: "+opencount);
    }
}
