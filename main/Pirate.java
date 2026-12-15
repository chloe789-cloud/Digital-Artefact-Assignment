package main;

// creates pirate class 
// reprsents pirate avatar 
public class Pirate extends Player {     // inherits from the player class

    public Pirate(int rowPosition, int columnPosition) {         // creates pirate at starting position

        // 'P' is the pirate's symbol and 5 is the pirate's bonus coins 
        super("P", rowPosition, columnPosition, 5);      //  calls parents Player constructor
    }

    // pirate's avatar description
    public String toString() {      // reuse parents toString() 
        return "You are the " + getName() + super.toString();
    }
}
