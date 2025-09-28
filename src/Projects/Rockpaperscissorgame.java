package Projects;

import java.util.Random;
import java.util.Scanner;

// Rock-Paper-Scissors Game
class Rockpaperscissorgame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);          // Scanner for user input
        System.out.println("Best of luck!");
        Random random = new Random();                 // Random for computer choice

        // Play 3 rounds
        for(int i=1; i<=3; i++){

            // Show round number
            if(i==1){
                System.out.println("\n1st match...!");
            }
            else if(i==2){
                System.out.println("2nd match...!");
            }
            else{
                System.out.println("Last match...!");
            }

            // Computer chooses a random number: 0 = Rock, 1 = Paper, 2 = Scissors
            int computerinput = random.nextInt(3);

            // User enters choice
            System.out.println("Enter 0 for Rock, 1 for Paper, 2 for Scissors:");
            int userinput = sc.nextInt();

            // Game logic
            if (userinput == computerinput) {
                // Both choose same → Draw
                System.out.println("It's a Draw!");
            }
            // Computer wins cases
            else if( (userinput==0 && computerinput==1) ||   // Paper beats Rock
                    (userinput==1 && computerinput==2) ||   // Scissors beat Paper
                    (userinput==2 && computerinput==0) ) {  // Rock beats Scissors
                System.out.println("Computer Wins! 😢 Try again.");
            }
            // Otherwise, User wins
            else {
                System.out.println("🎉 Congratulations, You Win!");
            }

            // Show what computer chose
            if(computerinput==0){
                System.out.println("Computer chose Rock \n");
            }
            else if(computerinput==1){
                System.out.println("Computer chose Paper \n");
            }
            else {
                System.out.println("Computer chose Scissors \n");
            }
        }

        // End of game message
        System.out.println("Game Finished! Thank you for playing.");
    }
}
