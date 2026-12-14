package main;
public class Pirate extends Player{

    public  Pirate(int rowPosition, int columnPosition){
        super("P",rowPosition, columnPosition, 5);
    

    }

    public String toString(){
        return "You are the " +getName()+ super.toString();
    }
}