/*
==========================================
Project : Legends of Eldoria
Version : 0.2

Topics Learned:
- Variables
- Scanner
- Expressions
- Output Formatting

Author: Berkin Kara
==========================================
*/
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("       LEGENDS OF ELDORIA");
        System.out.println("==========================================\n");

        System.out.println("Press ENTER to start your adventure...");
        sc.nextLine();

        System.out.println("Welcome, traveler!");
        System.out.println("Before your adventure begins...");
        System.out.println("Let's create your character.\n");

        // ============================
        // CHARACTER CREATION
        // ============================

        System.out.print("Enter your character's name: ");

        String characterName = sc.nextLine();

        System.out.print("Enter your character's age: ");

        int characterAge = sc.nextInt();

        System.out.print("Enter your character's height (m): ");

        double characterHeight = sc.nextDouble();

        sc.nextLine();
        System.out.print("Choose your starting weapon: ");

        String characterWeapon  = sc.nextLine();

        System.out.print("Your hero is ready!");

        System.out.println("\n");

        int startingGold = 500;

        System.out.println("┌──────────────────────────────────────────┐");
        System.out.println("│ Name            : "+characterName+"      │");
        System.out.println("│ Age             : "+characterAge+"       │");
        System.out.println("│ Height          : "+characterHeight+"    │");
        System.out.println("│ Weapon          : "+characterWeapon+"    │");
        System.out.println("│ Gold            : "+startingGold+"       │");
        System.out.println("└──────────────────────────────────────────┘");

        System.out.println("\n");

        System.out.println("The road ahead is full of danger...");
        System.out.println("Press ENTER to begin your adventure...");
        sc.nextLine();


        int gold = startingGold;
        int chestGold = 100;

        System.out.println("You continue on your way and come across a forest; do you want to go inside?" +
                "(yes/no)");

        String decision = sc.nextLine();

        if (decision.equals("yes")) {
            System.out.print("Beautiful... you are just like a brave warrior..\n" +
                    "You walked inside.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }
        else if (decision.equals("no")) {
            System.out.println("I'm sorry, but you're a coward..\n" +
                    "You kept walking...");
            System.out.println("press ENTER...");
            sc.nextLine();
        }

        // ============================
        // THE FOREST
        // ============================

        System.out.println("\n==========================================");
        System.out.println("              THE FOREST");
        System.out.println("==========================================");
        System.out.print("Press ENTER...");
        sc.nextLine();

        System.out.println("\nYou are walking through an ancient forest...");
        System.out.println("The wind is cold.");
        System.out.println("The trees are silent.");

        System.out.println("As you move forward, you hear footsteps." +
                "You thought you were alone here.");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("You found an old note on the ground while walking." +
                "Press ENTER to open.");
        sc.nextLine();
        System.out.println("Old Note\n" +
                "\n" +
                "\"The king disappeared\n" +
                "17 years ago.\n" +
                "\n" +
                "Nobody knows why...\"");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("Strange... keep walking.");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("You see a man who was following you." +
                "She ran away as soon as you noticed her.");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("Suddenly, you notice an old treasure chest!\n");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.print("Press ENTER to open the chest...");
        sc.nextLine();

        System.out.println("\n*The chest slowly opens...*");
        System.out.println("✨ You found " + chestGold + " Gold! And a sword!");
        System.out.println("Press ENTER...");
        sc.nextLine();

        gold += chestGold;

        System.out.println("Current Gold: " + gold + "\n");
        System.out.println("Do you want to equip it?\n" +
                "\n" +
                "(yes/no)?");

        String win = sc.nextLine();
        if (win.equals("yes")) {
            System.out.println("You equipped the Iron Sword.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }
        else if (win.equals("no")) {
            System.out.println("You left the sword where it was.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }

        System.out.print("Do you want to leave the forest, or continue the journey?" +
                "(continue/exit)");

        String leave = sc.nextLine();

        if (leave.equals("continue")) {
            System.out.println("A sad death: you were attacked by cave guardians.");
            System.out.println("Press ENTER...");
            sc.nextLine();
            System.out.println("END 1/5");
        }
        else  if (leave.equals("exit")) {
            System.out.println("The right choice; caves can be dangerous.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }

        System.out.println("As you were moving along the road, a sign appeared before you.\n" +
                "THE MERCHANT'S SHOP----->\n" +
                "<-----MYSTERIOUS PATH");
        System.out.println("Which one are you going to?\n" +
                "(THE MERCHANT'S SHOP/MYSTERIOUS PATH)");

        String whichOne = sc.nextLine();

        if (whichOne.equals("THE MERCHANT'S SHOP")) {
            System.out.println("You made your way to THE MERCHANT'S SHOP...");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }
        else if (whichOne.equals("MYSTERIOUS PATH")) {
            System.out.println("You made your way to MYSTERIOUS PATH...");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("As you made your way through the depths of the forest, you heard a strange sound...");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("There is a bad feeling inside..." +
                    "You feel like you're being followed.");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("A strange-looking man sprang out in front of you!");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("mysterious man: \n" +
                    "What are you doing here?");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("mysterious man: \n" +
                    "Anyway, it doesn't matter.");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("mysterious man: \n" +
                    "Don't wander around here too much..." +
                    "You might not see pleasant things..");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("It was strange. He quickly walked away; even though you called out to him, he didn't pay any attention.");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("What are you going to do now? Are you continuing on your way?\n" +
                    "continue/go back");

            String forward = sc.nextLine();
            
            if(forward.equals("continue")) {
                System.out.println("You continued to move forward.");
                System.out.println("Press ENTER...");
                sc.nextLine();
            }
            else if (forward.equals("come back")) {
                System.out.println("You're coming back fast.");
                System.out.println("Press ENTER...");
                sc.nextLine();
            }
        }

        //shop items
        int sword = 120;
        int shield = 100;
        int mace = 80;
        int spear = 150;

        System.out.println("You continue your journey...");
        sc.nextLine();
        System.out.println("After walking for several minutes...");
        sc.nextLine();
        System.out.println("You notice a small wooden shop beside the road.");
        sc.nextLine();
        System.out.println("Smoke rises from the chimney.");
        sc.nextLine();
        System.out.println("An old man is waiting outside.");
        sc.nextLine();
        System.out.println("Press ENTER...");
        sc.nextLine();

        // ============================
        // MERCHANT SHOP
        // ============================

        System.out.println("==========================================");
        System.out.println("             THE MERCHANT'S SHOP");
        System.out.println("==========================================");

        System.out.println("\"Haha...\"");
        System.out.println("Press ENTER to continue...");
        sc.nextLine();
        System.out.println("I knew someone would pass by today.");
        System.out.println("Press ENTER...");
        sc.nextLine();
        System.out.println("Merchant: \n" +
                "Welcome, traveler!");
        System.out.println("Press ENTER...");
        sc.nextLine();
        System.out.println("Merchant: \n" +
                "What wind blew you here?");
        System.out.println("Press ENTER...");
        sc.nextLine();
        System.out.println("Merchant:\n" +
                "\"How was your trip?\n" +
                "You look tired");
        sc.nextLine();
        System.out.println("Press ENTER...");
        System.out.println("Merchant: \n" +
                "Come.\n" +
                "\n" +
                "Take a look at my collection.\n" +
                "\n" +
                "You might find something that catches your eye.");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("(Displays the merchant's products.)");

        System.out.println("====================================");
        System.out.println("Sword  - " + sword + " Gold");
        System.out.println("Shield - " + shield + " Gold");
        System.out.println("Mace   - " + mace + " Gold");
        System.out.println("Spear  - " + spear + " Gold");
        System.out.println("=====================================");

        System.out.println("\n(Weapon selection will be available in a future update.)");
        System.out.println("Press ENTER...");
        sc.nextLine();
        System.out.println("==========================================\n" +
                "        END OF VERSION 0.2\n" +
                "==========================================\n" +
                "\n" +
                "Thank you for playing!\n" +
                "\n" +
                "The adventure will continue...\n" +
                "\n" +
                "==========================================");

        sc.close();
    }
}