package main;

// creates wizard class 
// reprsents wizard avatar 
public class Wizard extends Player {     // inherits from the player class

    public Wizard(int rowPosition, int columnPosition) {    // creates wizard at starting position

        // 'W' is the wizards symbol and 2 is the wizard's bonus coins 
        super("W", rowPosition, columnPosition, 2);     //  calls parents Player constructor
    }

    // wizard's avatar description
    public String toString() {       // reuse parents toString() 
        return "You are the " + getName() + super.toString();
    }
}
