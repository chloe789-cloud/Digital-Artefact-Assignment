public class Board {
    private int column;
    private int row;

    private String[][] grid; // 2D array created


    public Board(int column, int row)
    {
        this.column = column;
        this.row = row;

        grid = new String [row][column]; // initialised

    
        for(int i = 0; i < row; i++){ // loop through rows
            for(int j = 0; j < column; j++){ // loop through columns
                grid[i][j] = "?"; // print each column
                }
            }
        }
        public void DisplayGrid()
        {
            for (int i = 0; i < row; i++) {

                for (int j = 0; j < column; j++) {
                    System.out.print("[  " + grid[i][j] + "  ]"); // prints the array
                }

                System.out.println();
            }
    
        }

        public void ChoosePosition(String playerName, int rowPosition, int columnPosition)
        {
            if(rowPosition >= 0 && rowPosition < 10 && columnPosition >= 0 && columnPosition <7)
                grid[rowPosition][columnPosition] = playerName;
                
        }
    


    }

       




