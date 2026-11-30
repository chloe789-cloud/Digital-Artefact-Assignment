public class Player {
    private int gold;
    private int rowPosition;
    private int columnPosition;

    public Player(int rowPosition,int columnPosition){
        this.gold = 0;
        this.rowPosition = rowPosition;
        this.columnPosition = columnPosition;
    }

    public void collectGold(int amount){
        gold += amount;
    }

    public String toString(){
        return "You have collected " + gold + " gold coins and are currently in position " + rowPosition + "," + columnPosition;
    }
    
}

public class Explorer extends Player{
    private String name;
    
    public Explorer(String name, int gold, int rowPosition, int columnPosition){
        super(rowPosition, columnPosition);
        this.name = name;

    }

    public String toString(){
        return "You are a " + name + super.toString();
}
}