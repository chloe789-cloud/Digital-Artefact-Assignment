package main;

// creates player class 
public class Player {

    private int gold;
    private int rowPosition;
    private int columnPosition;
    private String name;
    private int bonus;

    // initalises the players parameters 
    public Player(String name, int rowPosition, int columnPosition, int bonus) {
        this.gold = 0;
        this.rowPosition = rowPosition;
        this.columnPosition = columnPosition;
        this.name = name;
        this.bonus = bonus;
    }

    // amount of gold coins collected
    public void collectGold(int amount) {
        gold += amount;
    }

    // returns total gold collected
    public int getGold() {
        return gold;
    }

    public int getBonus() {
        return bonus;
    }

    // returns the player's name
    public String getName() {
        return name;
    }

    // returns the player's current row position 
    public int getRowPosition() {
        return rowPosition;
    }

    // returns the player's current column position 
    public int getColumnPosition() {
        return columnPosition;
    }

    // returns players beginning game status of their gold and coordinates
    public String toString() {
        return " you have collected " + gold + " gold coins and are currently in position " + rowPosition + "," + columnPosition;
    }

    // moves players position by one square, check the boundary to prevent player from leaving the board
    // choose movement direction: up, down, left, right
    public void move(String movement, int row, int column) {
        // Change movement to lower case so only have to check against lower case
        movement = movement.toLowerCase();

        if (movement.equals("up") && rowPosition > 0) {
            rowPosition -= 1;
        } else if (movement.equals("down") && rowPosition < (row - 1)) // subtract 1 to match index positions of the array
        {
            rowPosition += 1;
        } else if (movement.equals("right") && columnPosition < (column - 1)) // subtract 1 to match index positions of the array
        {
            columnPosition += 1;
        } else if (movement.equals("left") && columnPosition > 0) {
            columnPosition -= 1;
        }

    }

}
