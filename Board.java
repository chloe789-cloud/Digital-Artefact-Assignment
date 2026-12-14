
public class Board {

    private int column;
    private int row;

    private String[][] grid; // 2D array created
    private boolean[][] exploredPlaces;
    // private int [][] coinsLocation;

    public Board(int column, int row) {
        this.column = column;
        this.row = row;

        grid = new String[row][column]; // initialised
        exploredPlaces = new boolean[row][column];

        // Coin coin1 = new Coin(2);
        // Coin coin2 = new Coin(6);
        // grid[2][3] = "*"; // coin1
        // grid[5][1] = "*"; // coin2


        for (int i = 0; i < row; i++) { // loop through rows
            for (int j = 0; j < column; j++) { // loop through columns
                grid[i][j] = "?"; // print each column
            }
        }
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

}
