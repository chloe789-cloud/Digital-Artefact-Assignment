public class Explorer extends Player{

    public  Explorer(String name, int rowPosition, int columnPosition){
        super(name, rowPosition, columnPosition);
    }

    public String toString(){
        return "You are the " + getName()+ super.toString();
    }
}