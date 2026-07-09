/*
==========================================
Project : Legends of Eldoria
Version : 0.1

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

        // ============================
        // THE FOREST
        // ============================

        System.out.println("\n==========================================");
        System.out.println("              THE FOREST");
        System.out.println("==========================================");

        System.out.println("\nYou are walking through an ancient forest...");
        System.out.println("The wind is cold.");
        System.out.println("The trees are silent.");
        System.out.println("Suddenly, you notice an old treasure chest!\n");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.print("Press ENTER to open the chest...");
        sc.nextLine();

        System.out.println("\n*The chest slowly opens...*");
        System.out.println("✨ You found " + chestGold + " Gold!");

        gold += chestGold;

        System.out.println("Current Gold: " + gold + "\n");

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
                "        END OF VERSION 0.1\n" +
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