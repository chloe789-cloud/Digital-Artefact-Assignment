public class Player {
    private int gold;
    private int rowPosition;
    private int columnPosition;
    private String name;

    public Player(String name, int rowPosition,int columnPosition){
        this.gold = 0;
        this.rowPosition = rowPosition;
        this.columnPosition = columnPosition;
        this.name = name;
    }

    public void collectGold(int amount){
        gold += amount;
    }

    public String getName() {
        return name;
    }

    public String toString(){
        return " you have collected " + gold + " gold coins and are currently in position " + rowPosition + "," + columnPosition;
    }

    public void move(String movement){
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
