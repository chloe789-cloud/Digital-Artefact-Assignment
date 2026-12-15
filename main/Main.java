package main;

// main class created 
// creates game objects and coordinates the start of gameplay
public class Main {

    public static void main(String[] args) {

        Board board = new Board(7, 10);     // creates the board with 7 columns and 10 rows

        Game game = new Game();                         // creates game object 

        Player player = game.startGame();           // starts the game, player chooses avatar

        // player's starting position
        board.choosePosition(player.getName(), player.getRowPosition(), player.getColumnPosition());

        board.displayGrid();        // inital board displayed

        game.playGame(player, board);            // calls game class to begin 

    }
}
