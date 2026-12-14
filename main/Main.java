package main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Board B = new Board(7, 10);
        Player player = startGame();
        B.choosePosition(player.getName(), player.getRowPosition(), player.getcolumnPosition());
        B.DisplayGrid();

        playGame(player, B);

    }

    public static Player startGame() {

        // choose an avatar if statements - different avatars have different powers 
        Scanner scanner = new Scanner(System.in);
        //initial greeting
        System.out.println("================================\n"
                + //
                "     TREASURE QUEST\n"
                + //
                "    THE LOST KINGDOM\n"
                + //
                "================================");
        System.out.println("To begin, please choose an avatar:\n");
        System.out.println("1. Explorer\n");
        System.out.println("2. Wizard\n");
        System.out.println("3. Pirate\n");
        String avatar = scanner.nextLine();

        Player player = null;

        if (avatar.equals("1")) {
            player = new Explorer(0, 0);
            System.out.println("You have unlocked the power to earn 3 bonus coins.");
        } else if (avatar.equals("2")) {
            player = new Wizard(0, 0);
            System.out.println("You have unlocked the power to earn 2 bonus coins.");
        } else if (avatar.equals("3")) {
            player = new Pirate(0, 0);
            System.out.println("You have unlocked the power to earn 5 bonus coins.");
        }

        if (player != null) {
            System.out.println(player.toString());

        }
        return player;
    }

    public static void playGame(Player player, Board B) {
        Scanner scanner1 = new Scanner(System.in); // doesn't create scanner each time outside loop
        do {

            System.out.println("Would you like to move left,right, up or down");
            String movement = scanner1.nextLine();
            // Store old positions
            int previousRow = player.getRowPosition();
            int previousColumn = player.getcolumnPosition();

            player.move(movement);

            B.checkCoin(player);

            // Mark old positions as explored
            B.ExploredCoordinates(previousRow, previousColumn);

            B.choosePosition(player.getName(), player.getRowPosition(), player.getcolumnPosition());
        

            B.DisplayGrid();

        } while (player.getGold() < 10);

        System.out.println("==============================");
        System.out.println("          GAME OVER!");
        System.out.println("==============================");
        System.out.println("Congratulations! You've collected "
        + player.getGold() + " gold coins!");
    }
}
