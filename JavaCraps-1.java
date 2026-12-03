import java.util.Scanner;


public class JavaCraps {
   public static void main(String[] args) {
      
       // TODO 1: Object Creation
       // Instantiate a new Scanner object named 'input' to read from System.in
       Scanner input = new Scanner(System.in);
      
       boolean keepPlaying = true;
       System.out.println("🎲 Welcome to Street Craps! 🎲");
      
       // Main game loop
       while (keepPlaying) {
           System.out.println("\n--- NEW ROUND ---");
           System.out.println("Press Enter to roll the Come Out roll...");
           input.nextLine();
          
           // TODO 2: Static Math Class
           // Use Math.random() to simulate rolling two 6-sided dice.
           // Remember Math.random() returns a double from 0.0 to 0.999...
           // You must cast it to an (int) and shift the range to 1-6.
           int dice1 = (int) (Math.random() * 6) + 1; //first casts Math.random() into an integer after multiplication, and then shifts the range
           int dice2 = (int) (Math.random() * 6) + 1;
          
           int comeOutRoll = dice1 + dice2;
           System.out.println("You rolled a " + comeOutRoll);
          
           // TODO 3: If / Else If Statements
           // Write the logic to check for a Pass (7 or 11) or a Crap (2, 3, or 12)
           if (comeOutRoll == 7 || comeOutRoll == 11) {
               System.out.println("Pass! You win the come out roll!");
           }
           else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12) {
               System.out.println("Craps! You lose.");
           }
           else {
               // If it's not a win or loss, it becomes the Point
               int point = comeOutRoll;
               System.out.println("The Point is now: " + point);
              
               int currentRoll = 0;
              
               // TODO 4: De Morgan's Law
               // This while loop keeps going until currentRoll is the point or a 7
               // currentRoll starts at 0 so it always runs at least once
               // every time through it rolls two dice and adds them up
               // when currentRoll hits the point or 7 the loop stops
               boolean winCondition = !(currentRoll == point || currentRoll == 7);
               while (winCondition) {
                   System.out.println("Press Enter to roll for the point...");
                   input.nextLine();
                  
                   dice1 = (int)(Math.random() * 6) + 1;
                   dice2 = (int)(Math.random() * 6) + 1;
                   currentRoll = dice1 + dice2;
                  
                   System.out.println("You rolled a " + currentRoll);
               }
              
               // Check why the loop stopped to determine win or loss
               if (currentRoll == point) {
                   System.out.println("You hit the point! You win!");
               } else {
                   System.out.println("7 Out! You lose.");
               }
           }
          
           System.out.print("\nDo you want to play again? (yes/no): ");
           String response = input.nextLine();
          
           // TODO 5: String .equals() method
           // response is equated to what the player typed
           // response.equals("yes") checks if they typed yes
           // yes means keepPlaying stays true and it runs another round
           // anything else sets keepPlaying to false and the game ends
           if (response.equals("yes")) {
               keepPlaying = true;
           } else {
               keepPlaying = false;
               System.out.println("Thanks for playing!");
           }
       }
      
       input.close();
   }
}
