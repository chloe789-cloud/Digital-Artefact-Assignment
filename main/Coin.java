package main;

// creates coin class and represents a coin that can be collected by the player 
// stores its amount and location
public class Coin {

    private int amount;
    private int row;
    private int column;

    public Coin(int amount, int row, int column) {
        this.amount = amount;
        this.row = row;
        this.column = column;
    }

    // returns the coin's amount
    public int getAmount() {
        return amount;
    }

    // returns the coin's row position
    public int getRow() {
        return row;
    }

    // returns the coin's column position
    public int getColumn() {
        return column;
    }
}
