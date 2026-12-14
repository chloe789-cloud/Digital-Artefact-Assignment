package main;

public class Board {

    private int column;
    private int row;

    private String[][] grid; // 2D array created
    private boolean[][] exploredPlaces;
    private Coin[][] coins;

    public Board(int column, int row) {
        this.column = column;
        this.row = row;

        grid = new String[row][column]; // initialised
        exploredPlaces = new boolean[row][column];
        coins = new Coin[row][column];

        for (int i = 0; i < row; i++) { // loop through rows
            for (int j = 0; j < column; j++) { // loop through columns
                grid[i][j] = "?"; // print each column
            }
        }

        Coin coin1 = new Coin(2, 2, 3);
        Coin coin2 = new Coin(4, 5, 1);
        Coin coin3 = new Coin(3, 6, 5);
        Coin coin4 = new Coin(5,4,6 );

        coins[2][3] = coin1; // coin1
        coins[5][1] = coin2; // coin2
        coins[6][5] = coin3; // coin 3
        coins[4][6] = coin4; // coin 4

        grid[2][3] = "*";
        grid[5][1] = "*";
        grid[6][5] = "*";
        grid[4][6] = "*";
    }

    public void DisplayGrid() {
        for (int i = 0; i < row; i++) {

            for (int j = 0; j < column; j++) {
                System.out.print("[  " + grid[i][j] + "  ]"); // prints the array
            }

            System.out.println();
        }

    }

    public void choosePosition(String playerName, int rowPosition, int columnPosition) {
        if (rowPosition >= 0 && rowPosition < 10 && columnPosition >= 0 && columnPosition < 7) {
            grid[rowPosition][columnPosition] = playerName;
        }

    }

    public void ExploredCoordinates(int rowPosition, int columnPosition) {
        if (rowPosition >= 0 && rowPosition < 10 && columnPosition >= 0 && columnPosition < 7) {
            exploredPlaces[rowPosition][columnPosition] = true;
            grid[rowPosition][columnPosition] = " ";
        }
    }

    public boolean hasCoin(int row, int column) {
        return grid[row][column].equals("*");

    }

    public int getCoinAmount(int row, int column){
        return coins[row][column].getAmount();
    }

    public void checkCoin(Player player){

        int currentRow = player.getRowPosition();
        int currentColumn = player.getcolumnPosition();

        if(hasCoin(currentRow, currentColumn)){

            int amount = getCoinAmount(currentRow, currentColumn);

            player.collectGold(amount);

            System.out.println("You've collected " + amount + " gold coins");
            System.out.println("Total gold coins collected: " + player.getGold());

            coins[currentRow][currentColumn]= null;
            grid [currentRow][currentColumn] = " ";

        }
    }
}




