package main;

// creates explorer class 
// reprsents explorer avatar 
public class Explorer extends Player {   // inherits from the player class

    public Explorer(int rowPosition, int columnPosition) {   // creates explorer at starting position

        // 'E' is the explorers symbol and 3 is the explorer's bonus coins 
        super("E", rowPosition, columnPosition, 3);     //  calls parents Player constructor
    }

    // explorer's avatar description
    public String toString() {   // reuse parents toString() 
        return "You are the " + getName() + super.toString();
    }
}
