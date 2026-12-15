package main;

// creates board class 
// manages coin locations, player's position and explored locations
public class Board {

    private int column;         // stores board dimensions 
    private int row;

    private String[][] grid;                // 2D array created storing what is displayed in each location
    private boolean[][] exploredPlaces;     // 2D array created storing previously explored locations
    private Coin[][] coins;                 // 2D array created storing coin objects in their corresponding locations 

    public Board(int column, int row) {     // board created 
        this.column = column;
        this.row = row;

        grid = new String[row][column]; // initialised all arrays
        exploredPlaces = new boolean[row][column];
        coins = new Coin[row][column];

        // nested loops initialise every location as unexplored (?)
        for (int i = 0; i < row; i++) { // loop through rows
            for (int j = 0; j < column; j++) { // loop through columns
                grid[i][j] = "?"; // print each column
            }
        }

        // creates coin objects with the value amount and coordinates
        Coin coin1 = new Coin(2, 2, 3);
        Coin coin2 = new Coin(4, 5, 1);
        Coin coin3 = new Coin(3, 6, 5);
        Coin coin4 = new Coin(5, 4, 6);

        coins[2][3] = coin1; // coin 1
        coins[5][1] = coin2; // coin 2       // each coin in corresponding location in the coins array
        coins[6][5] = coin3; // coin 3
        coins[4][6] = coin4; // coin 4

        grid[2][3] = "*";
        grid[5][1] = "*";       // displays an * to represent the coin on the board
        grid[6][5] = "*";
        grid[4][6] = "*";
    }

    // displays the current state of the board
    public void displayGrid() {
        for (int i = 0; i < row; i++) {

            for (int j = 0; j < column; j++) {
                System.out.print("[  " + grid[i][j] + "  ]"); // prints the array
            }

            System.out.println();     // move to new line after each row
        }

    }

    // updates the board to display player's current position
    // playerName relates to the symbol representing the player 
    public void choosePosition(String playerName, int rowPosition, int columnPosition) {

        // checks coordinates are within the boundaries of the board
        if (rowPosition >= 0 && rowPosition < row && columnPosition >= 0 && columnPosition < column) {
            grid[rowPosition][columnPosition] = playerName;
        }

    }

    // marks a position as explored when the player moves away from it
    public void exploredCoordinates(int rowPosition, int columnPosition) {

        // checks coordinates are within the boundaries of the board
        if (rowPosition >= 0 && rowPosition < row && columnPosition >= 0 && columnPosition < column) {

            // track position has been explored 
            exploredPlaces[rowPosition][columnPosition] = true;

            // changes the symbol to represent the coordinate has been explored  
            grid[rowPosition][columnPosition] = " ";
        }
    }

    // checks whether the coin is in the coordinates
    public boolean hasCoin(int row, int column) {
        return grid[row][column].equals("*");           // true if the coordinate position contains *

    }

    // gets the number of gold coins stored in the coin object
    public int getCoinAmount(int row, int column) {
        return coins[row][column].getAmount();
    }

    // checks players current position for a coin
    // if there is a coin, it's added to the players total of gold coins collected
    public void checkCoin(Player player) {

        int currentRow = player.getRowPosition();       // gets current coordinates 
        int currentColumn = player.getColumnPosition();

        if (hasCoin(currentRow, currentColumn)) {

            int amount = getCoinAmount(currentRow, currentColumn);

            player.collectGold(amount);                 // adds coins to total

            System.out.println("You've collected " + amount + " gold coins");
            System.out.println("Total gold coins collected: " + player.getGold());

            coins[currentRow][currentColumn] = null;        // removes coin from both array 
            grid[currentRow][currentColumn] = " ";          // the same coin cannot be collected agaim 

        }
    }
}
