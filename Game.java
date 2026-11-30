import java.util.Scanner;
public class Game
{
    public static void startGame(String[] args )
    {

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

        if(avatar.equals("1"))
        {
            System.out.println("You have chosen to be the Explorer and have unlocked the power to earn 3 bonus coins");
        }
        else if(avatar.equals("2"))
        {
            System.out.println("You have chosen to be the Wizard and have unlocked the power to earn 2 bonus coins");
        }
        else if(avatar.equals("3"))
        {
            System.out.println("You have chosen to be the Pirate and have unlocked the power to earn 5 bonus coins");
        }
    
    }
}