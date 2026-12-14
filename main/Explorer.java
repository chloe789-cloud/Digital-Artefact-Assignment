package main;
public class Explorer extends Player{

    public  Explorer(int rowPosition, int columnPosition){
        super("E", rowPosition, columnPosition, 3);
    }

    public String toString(){
        return "You are the " + getName()+ super.toString();
    }
}