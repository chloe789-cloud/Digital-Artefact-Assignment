package main;
public class Player {
    private int gold;
    private int rowPosition;
    private int columnPosition;
    private String name;
    private int bonus;

    public Player(String name, int rowPosition,int columnPosition, int bonus){
        this.gold = 0;
        this.rowPosition = rowPosition;
        this.columnPosition = columnPosition;
        this.name = name;
        this.bonus = bonus;
    }

    public void collectGold(int amount){
        gold += amount;
    }

    public int getGold(){
        return gold;
    }

    public String getName() {
        return name;
    }

    public int getRowPosition(){
        return rowPosition;
    }

    public int getcolumnPosition(){
        return columnPosition;
    }

    public String toString(){
        return " you have collected " + gold + " gold coins and are currently in position " + rowPosition + "," + columnPosition;
    }

    public void move(String movement){
        // Change movement to lower case so only have to check against lower case
        movement = movement.toLowerCase();

        if(movement.equals("up") && rowPosition > 0)
        {
            rowPosition -= 1; 
        }

        else if(movement.equals("down") && rowPosition < 9)
        {
            rowPosition += 1;
        }

        else if(movement.equals("right") && columnPosition < 6)
        {
            columnPosition += 1;
        }

        else if(movement.equals("left") && columnPosition > 0)
        {
            columnPosition -= 1; 
        }

    


    }
    
}
