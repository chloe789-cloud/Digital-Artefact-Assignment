package main;

import java.util.Scanner;

// create game class to manage game play
// manages player choice, player movement, coin collection and final score 


      public class Game {

        public Player startGame() {

            // choose an avatar if statements - different avatars have different powers 
            Scanner scanner = new Scanner(System.in);

            //initial greeting game introduction
            System.out.println("""
                           ================================
                                TREASURE QUEST
                               THE LOST KINGDOM
                           ================================""" //
            //
            //
            );

            Player player = null;       // initialises the player before avatar is assigned


            while (player == null){
            
            
            // displays player choices 
            System.out.println("To begin, please choose an avatar. Please enter 1, 2 or 3:\n");
            System.out.println("1. Explorer\n");
            System.out.println("2. Wizard\n");
            System.out.println("3. Pirate\n");
            
            String avatar = scanner.nextLine();     // reads avatar choice 


            // selection if statements 
            if (avatar.equals("1")) {
                player = new Explorer(0, 0);
                System.out.println("You have unlocked the power to earn 3 bonus coins.");
            } else if (avatar.equals("2")) {
                player = new Wizard(0, 0);
                System.out.println("You have unlocked the power to earn 2 bonus coins.");
            } else if (avatar.equals("3")) {
                player = new Pirate(0, 0);
                System.out.println("You have unlocked the power to earn 5 bonus coins.");
            } else {
                // error message if invalid selection
                System.out.println("Invalid selection. Please chose 1, 2 or 3:");
            }

        }

        System.out.println (player.toString()); // display player info if valid avatar chosen

        return player;   // returns chosen player


    }
    

    // controls the loop which plays the game until 10 coins are collected
    public void playGame(Player player, Board board) {

        Scanner scanner1 = new Scanner(System.in); // doesn't create scanner each time outside loop 
        // recieves player movement choices

        // do-while loop allows movement before winning condition is checked
        do {

            System.out.println("Would you like to move left,right, up or down");
            String movement = scanner1.nextLine();      // players movement choice
            // Store old positions
            int previousRow = player.getRowPosition();
            int previousColumn = player.getColumnPosition();

            player.move(movement, 10, 7);   // checks boundaries

            board.checkCoin(player);        // check coin position

            // Mark old positions as explored
            board.exploredCoordinates(previousRow, previousColumn);

            // updates player's new position
            board.choosePosition(player.getName(), player.getRowPosition(), player.getColumnPosition());

            // board displayed after every move
            board.displayGrid();

        } while (player.getGold() < 10);        // condition, end game when 10 coins or more collected

        int finalGold = player.getGold() + player.getBonus();   // calculate total including bonus

        System.out.println("==============================");       // game over message and final score
        System.out.println("          GAME OVER!");
        System.out.println("==============================");
        System.out.println("Congratulations! You've collected " + player.getGold() + " gold coins!");
        System.out.println("Avatar bonus:" + player.getBonus());
        System.out.println("Final total:" + finalGold);
    }
}
