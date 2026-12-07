import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {
        Board B = new Board(7,10);
        Player player = startGame();
        B.ChoosePosition(player.getName(), 0, 0);
        B.DisplayGrid();
    }


    public static Player startGame(){
    
        // choose an avatar if statements - different avatars have different powers 
        Scanner scanner = new Scanner(System.in);
        //initial greeting
        System.out.println("================================\n" + //
                        "     TREASURE QUEST\n" + //
                        "    THE LOST KINGDOM\n" + //
                        "================================");
        System.out.println("To begin, please choose an avatar:\n");
        System.out.println("1. Explorer\n");
        System.out.println("2. Wizard\n");
        System.out.println("3. Pirate\n");
        String avatar = scanner.nextLine();

        Player player = null;

        if(avatar.equals("1"))
        {
            player = new Explorer("Explorer", 0, 0);
            System.out.println("You have unlocked the power to earn 3 bonus coins.");
        }
        else if(avatar.equals("2"))
        {
            player = new Wizard("Wizard", 0, 0);
            System.out.println("You have unlocked the power to earn 2 bonus coins.");
        }
        else if(avatar.equals("3"))
        {
            player = new Pirate("Pirate", 0, 0);
            System.out.println("You have unlocked the power to earn 5 bonus coins.");
        }

        if (player != null) {
    System.out.println(player.toString());

        
}
        
        return player;

        

}

    
}

