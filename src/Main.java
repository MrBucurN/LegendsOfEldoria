/*
==========================================
Project : Legends of Eldoria
Version : 0.3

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

        int health = 100;

        int attack = 10;

        int defense = 5;

        System.out.print("Your hero is ready!");

        System.out.println("\n");

        int startingGold = 500;

        /*System.out.println("┌──────────────────────────────────────────┐");
        System.out.println("│ Name            : "+characterName+"      │");
        System.out.println("│ Age             : "+characterAge+"       │");
        System.out.println("│ Height          : "+characterHeight+"    │");
        System.out.println("│ Weapon          : "+characterWeapon+"    │");
        System.out.println("│ Gold            : "+startingGold+"       │");
        System.out.println("└──────────────────────────────────────────┘");
        System.out.println("\n");
         */

        System.out.println("==============================\n" +
                "Name    : " + characterName +"\n" +
                "Age     : " + characterAge + "\n" +
                "Weapon  : " + characterWeapon +"\n" +
                "\n" +
                "Health  : " + health +"\n" +
                "Attack  : " + attack + "\n" +
                "Defense : " + defense +"\n" +
                "Gold    : " + startingGold + "\n" +
                "==============================");


        System.out.println("The road ahead is full of danger...");
        System.out.println("Press ENTER to begin your adventure...");
        sc.nextLine();


        int gold = startingGold;
        int chestGold = 100;

        System.out.println(
                "You continue on your journey and come across a mysterious forest.\n" +
                        "\n" +
                        "Do you want to enter it? (yes/no)"
        );

        String decision = sc.nextLine();

        if (decision.equals("yes")) {
            System.out.println("You truly have the heart of a warrior.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }
        else if (decision.equals("no")) {
            System.out.println("You decide not to enter the forest.");
            System.out.println("Press ENTER...");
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

        System.out.println("As you move forward, you hear footsteps.\n" +
                "\n" +
                "You thought you were alone...");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("While walking, you find an old note lying on the ground.");
        System.out.println("Press ENTER to open...");
        sc.nextLine();

        System.out.println("Old Note\n" +
                "\n" +
                "\"The king disappeared\n" +
                "17 years ago.\n" +
                "\n" +
                "Nobody knows why...\"");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("Strange...\n" +
                "\n" +
                "You continue walking.");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println(
                "You notice a man following you.\n" +
                        "He runs away as soon as you notice him."
        );
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("Suddenly, you notice an old treasure chest!\n");

        System.out.println("Press ENTER to open the chest...");
        sc.nextLine();

        System.out.println("\n*The chest slowly opens...*");
        System.out.println("✨ You found " + chestGold + " Gold! Along with an Iron Sword!");
        System.out.println("Press ENTER...");
        sc.nextLine();

        gold += chestGold;

        System.out.println("Current Gold: " + gold + " G\n");
        System.out.println("Do you want to equip it?\n" +
                "\n" +
                "(yes/no)?");

        String win = sc.nextLine();
        if (win.equals("yes")) {
            System.out.println("You equipped the Iron Sword.");
            System.out.println("Press ENTER...");
            attack += 8;
            System.out.println("Current Attack : " + attack);
            System.out.println("Press ENTER...");

            sc.nextLine();
        }
        else if (win.equals("no")) {
            System.out.println("You left the sword where it was.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }

        System.out.println(
                "Do you want to leave the forest,\n" +
                        "or continue exploring?\n" +
                        "\n" +
                        "(continue/exit)"
        );

        String leave = sc.nextLine();

        if (leave.equals("continue")) {
            System.out.println("A sad death: you were attacked by cave guardians.");
            System.out.println("Press ENTER...");
            sc.nextLine();
            System.out.println("END 1/5");
            System.exit(0);
        }
        else  if (leave.equals("exit")) {
            System.out.println("A wise choice.\n" +
                    "\n" +
                    "The caves can be dangerous.");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }

        System.out.println("As you were moving along the road, a sign appeared before you.\n" +
                "1.THE MERCHANT'S SHOP----->\n" +
                "<-----MYSTERIOUS PATH 2.");
        System.out.println("Which path will you choose?\n" +
                "(1/2)");

        String whichOne = sc.nextLine();

        if (whichOne.equals("1")) {
            System.out.println("You head toward the Merchant's Shop...");
            System.out.println("Press ENTER...");
            sc.nextLine();
        }
        else if (whichOne.equals("2")) {
            System.out.println("You head toward the Mysterious Path...");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("As you made your way through the depths of the forest, you heard a strange sound...");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println(
                    "You have a bad feeling...\n" +
                            "It feels like someone is following you."
            );
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("A strange-looking man sprang out in front of you!");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("Mysterious man: \n" +
                    "What are you doing here?");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("Mysterious man: \n" +
                    "Anyway, it doesn't matter.");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("Mysterious man: \n" +
                    "Don't wander around here for too long...\n" +
                    "You may witness things you'd rather not see.");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println("That was strange...\n" +
                    "\n" +
                    "He quickly disappeared into the darkness.");
            System.out.println("Press ENTER...");
            sc.nextLine();

            System.out.println(
                    "What will you do now?\n" +
                            "\n" +
                            "(continue/go back)"
            );

            String forward = sc.nextLine();
            
            if(forward.equals("continue")) {
                System.out.println("You continued to move forward.");
                System.out.println("Press ENTER...");
                sc.nextLine();
            }
            else if (forward.equals("go back")) {
                System.out.println("You quickly head back.");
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
                "\"How was your journey?\n" +
                "You look tired.");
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

        System.out.println("The merchant shows you his wares.");

        System.out.println("====================================");
        System.out.println("Sword  - (+8 ATK) " + sword + " Gold");
        System.out.println("Shield - (+6 DEF) " + shield + " Gold");
        System.out.println("Mace   - (+5 ATK  +1 DEF) " + mace + " Gold");
        System.out.println("Spear  - (+12 ATK) " + spear + " Gold");
        System.out.println("=====================================");

        System.out.println("Merchant: \n" +
                "Which one do you want? : ");
        String purchased = sc.nextLine();

        switch(purchased){
            case "sword":
                if (gold >= sword) {
                    gold -= sword;
                    attack += 8;
                    System.out.println("You purchased a Sword!");
                    System.out.println("Attack +8");
                    characterWeapon = "Sword";
                    System.out.println("Current Gold: " + gold);
                    System.out.println("Press ENTER...");
                    sc.nextLine();
                }
                else {
                    System.out.println("You don't have enough gold.");
                }
                break;

            case "shield":
                if (gold >= shield) {
                    gold -= shield;
                    defense += 6;
                    System.out.println("You purchased a Shield!");
                    System.out.println("defense +6");
                    System.out.println("Current Gold: " + gold);
                    System.out.println("Press ENTER...");
                    sc.nextLine();
                }
                else {
                    System.out.println("You don't have enough gold.");
                }
                break;
            case "mace":
                if (gold >= mace) {
                    gold -= mace;
                    attack += 5;
                    defense += 1;
                    System.out.println("You purchased a mace!");
                    System.out.println("Attack +5");
                    System.out.println("defense +1");
                    characterWeapon = "mace";
                    System.out.println("Current Gold: " + gold);
                    System.out.println("Press ENTER...");
                    sc.nextLine();
                }
                else {
                    System.out.println("You don't have enough gold.");
                }
                break;
            case "spear":
                if (gold >= spear) {
                    gold -= spear;
                    attack += 12;
                    System.out.println("You purchased a Spear!");
                    System.out.println("Attack +12");
                    System.out.println("Current Gold: " + gold);
                    characterWeapon = "Spear";
                    System.out.println("Press ENTER...");
                    sc.nextLine();
                }
                else {
                    System.out.println("You don't have enough gold.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }

        System.out.println("==============================\n" +
                "Name    : " + characterName +"\n" +
                "Age     : " + characterAge + "\n" +
                "Weapon  : " + characterWeapon +"\n" +
                "\n" +
                "Health  : " + health +"\n" +
                "Attack  : " + attack + "\n" +
                "Defense : " + defense +"\n" +
                "Gold    : " + gold + "\n" +
                "==============================");
        System.out.println("Press ENTER...");

        sc.nextLine();
        System.out.println("==========================================\n" +
                "        END OF VERSION 0.3\n" +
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