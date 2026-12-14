package main;
public class Wizard extends Player{

    public  Wizard(int rowPosition, int columnPosition){
        super("W", rowPosition, columnPosition, 2);

    }

    public String toString(){
        return "You are the " +getName()+ super.toString();
    }
}