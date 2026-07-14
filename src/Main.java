/*
==========================================
Project : Legends of Eldoria
Version : 0.4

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
        System.out.println("        LEGENDS OF ELDORIA");
        System.out.println("==========================================\n");

        System.out.println("Press ENTER to start your adventure...");
        sc.nextLine();

        System.out.println("Welcome, traveler!");
        System.out.println("Before your adventure begins...");
        System.out.println("Let's create your hero.\n");

        // ======================================
        // CHARACTER CREATION
        // ======================================

        System.out.print("Enter your character's name: ");
        String characterName = sc.nextLine();

        System.out.println("\nWelcome, " + characterName + "!");

        System.out.print("Enter your age: ");
        int characterAge = sc.nextInt();

        System.out.print("Enter your height (m): ");
        double characterHeight = sc.nextDouble();
        sc.nextLine();

        System.out.print("Choose your starting weapon: ");
        String characterWeapon = sc.nextLine();

        // ======================================
        // PLAYER STATS
        // ======================================

        int health = 100;
        int attack = 10;
        int defense = 5;
        int level = 1;
        int gold = 500;

        // ======================================
        // INVENTORY
        // ======================================

        String[] inventory = new String[10];
        int inventoryCount = 0;

        System.out.println("\n================================");
        System.out.println("         HERO CREATED");
        System.out.println("================================");
        System.out.println("Name    : " + characterName);
        System.out.println("Age     : " + characterAge);
        System.out.println("Height  : " + characterHeight + " m");
        System.out.println("Weapon  : " + characterWeapon);
        System.out.println("--------------------------------");
        System.out.println("Health  : " + health);
        System.out.println("Attack  : " + attack);
        System.out.println("Defense : " + defense);
        System.out.println("Gold    : " + gold);
        System.out.println("Level   : " + level);
        System.out.println("================================");

        int mainMenu;
        int playerMenu;

        do {

            System.out.println("\n================================");
            System.out.println("          MAIN MENU");
            System.out.println("================================");
            System.out.println("1 - Start Adventure");
            System.out.println("2 - Player Menu");
            System.out.println("3 - Inventory");
            System.out.println("4 - Quit");
            System.out.print("> ");

            mainMenu = sc.nextInt();

            switch (mainMenu) {

                case 1:
                    System.out.println("\nStarting your adventure...");
                    break;

                case 2:

                    do {

                        System.out.println("\n========== PLAYER ==========");
                        System.out.println("1 - Character");
                        System.out.println("2 - Skills");
                        System.out.println("3 - Quests (Coming Soon)");
                        System.out.println("4 - Back");
                        System.out.print("> ");

                        playerMenu = sc.nextInt();

                        switch (playerMenu) {

                            case 1:

                                System.out.println("\n========== CHARACTER ==========");
                                System.out.println("Name    : " + characterName);
                                System.out.println("Age     : " + characterAge);
                                System.out.println("Height  : " + characterHeight);
                                System.out.println("Weapon  : " + characterWeapon);
                                System.out.println("Level   : " + level);
                                System.out.println("Gold    : " + gold);
                                System.out.println("Health  : " + health);
                                break;

                            case 2:

                                System.out.println("\n========== SKILLS ==========");
                                System.out.println("Attack  : " + attack);
                                System.out.println("Defense : " + defense);
                                break;

                            case 3:

                                System.out.println("\nThis feature will be available in Version 0.5!");
                                break;

                        }

                    } while (playerMenu != 4);

                    break;

                case 3:

                    System.out.println("\n========== INVENTORY ==========");

                    if (inventoryCount == 0) {

                        System.out.println("Inventory is empty.");

                    } else {

                        for (int i = 0; i < inventoryCount; i++) {

                            System.out.println((i + 1) + ". " + inventory[i]);

                        }

                    }

                    break;

            }

        } while (mainMenu != 4 && mainMenu != 1);

        sc.nextLine();

        // ======================================
// THE FOREST
// ======================================

        System.out.println("\nThe road ahead is full of danger...");
        System.out.println("Press ENTER to begin your adventure...");
        sc.nextLine();

        int chestGold = 100;

        System.out.println("""
                You continue on your journey and discover
                a mysterious forest.
                
                Do you want to enter it?
                (yes / no)
                """);

        String decision = sc.nextLine();

        if (decision.equalsIgnoreCase("yes")) {

            System.out.println("You bravely step into the forest.");

        } else {

            System.out.println("You decide to stay outside...");
            System.out.println("But curiosity pulls you inside anyway.");

        }

        System.out.println("\n==========================================");
        System.out.println("               THE FOREST");
        System.out.println("==========================================");

        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("The wind is cold.");
        System.out.println("The trees are silent.");
        System.out.println("Something feels strange...");
        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("""
                While walking...
                
                You find an old note.
                """);

        System.out.println("""
                "The king disappeared
                17 years ago.
                
                Nobody knows why..."
                """);

        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("You continue walking...");
        System.out.println("Press ENTER...");
        sc.nextLine();

// ======================================
// FIRST GOBLIN
// ======================================

        System.out.println("""
                A Goblin appeared!
                
                1 - Attack
                2 - Run
                """);

        int fight = sc.nextInt();
        sc.nextLine();

        if (fight == 1) {

            System.out.println("""
                    Goblin defeated!
                    
                    +15 Gold
                    """);

            gold += 15;

            System.out.println("Current Gold : " + gold);

        } else {

            System.out.println("""
                    You escaped...
                    
                    But the Goblin hit you while running away.
                    """);

            health -= 5;

            System.out.println("Current Health : " + health);

        }

        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("""
                You notice someone watching you...
                
                But he disappears into the darkness.
                """);

        System.out.println("Press ENTER...");
        sc.nextLine();

// ======================================
// CHEST EVENT
// ======================================

        int openChest;

        do {

            System.out.println("""
                    You found a mysterious chest.
                    
                    1 - Open
                    2 - Ignore
                    """);

            openChest = sc.nextInt();
            sc.nextLine();

            switch (openChest) {

                case 1:

                    System.out.println("""
                            ✨ You found:
                            
                            +100 Gold
                            Iron Sword
                            """);

                    gold += chestGold;

                    System.out.println("Current Gold : " + gold);

                    System.out.println("""
                            Equip Iron Sword?
                            (yes / no)
                            """);

                    String equip = sc.nextLine();

                    if (equip.equalsIgnoreCase("yes")) {

                        characterWeapon = "Iron Sword";

                        attack += 8;

                        inventory[inventoryCount] = "Iron Sword";
                        inventoryCount++;

                        System.out.println("Iron Sword equipped!");
                        System.out.println("Attack +8");

                    } else {

                        System.out.println("You keep the sword in your inventory.");

                        inventory[inventoryCount] = "Iron Sword";
                        inventoryCount++;

                    }

                    break;

                case 2:

                    System.out.println("You decided to leave the chest behind.");
                    break;

                default:

                    System.out.println("Invalid choice.");

            }

        } while (openChest != 1 && openChest != 2);

        System.out.println("""
                Do you want to continue exploring
                or leave the forest?
                
                (continue / exit)
                """);

        String leave = sc.nextLine();

        if (leave.equalsIgnoreCase("continue")) {

            System.out.println("""
                    You entered the forbidden caves...
                    
                    The Cave Guardians attacked you.
                    
                    END 1 / 5
                    """);

            System.exit(0);

        }

        System.out.println("""
                You leave the forest safely.
                
                A crossroads appears ahead...
                """);
        // ======================================
// CROSSROADS
// ======================================

        System.out.println("""
                ==========================================
                             CROSSROADS
                ==========================================
                
                You continue walking...
                
                Soon you arrive at a crossroads.
                
                1 - Merchant's Shop
                2 - Mysterious Path
                """);

        int pathChoice;

        do {

            System.out.print("> ");
            pathChoice = sc.nextInt();
            sc.nextLine();

            switch (pathChoice) {

                case 1:

                    System.out.println("You head toward the Merchant's Shop...");
                    break;

                case 2:

                    System.out.println("You decide to explore the Mysterious Path.");
                    System.out.println("Press ENTER...");
                    sc.nextLine();

                    System.out.println("The forest becomes darker...");
                    System.out.println("Press ENTER...");
                    sc.nextLine();

                    System.out.println("""
                            A Goblin jumps out!
                            
                            1 - Attack
                            2 - Run
                            """);

                    int secondFight = sc.nextInt();
                    sc.nextLine();

                    if (secondFight == 1) {

                        System.out.println("""
                                Goblin defeated!
                                
                                +10 Gold
                                """);

                        gold += 10;

                        System.out.println("Current Gold : " + gold);

                    } else {

                        System.out.println("""
                                You escaped successfully.
                                
                                Sometimes running is the smarter choice.
                                """);

                    }

                    System.out.println("Press ENTER...");
                    sc.nextLine();

                    System.out.println("""
                            A mysterious man appears.
                            
                            "What are you doing here?"
                            """);

                    System.out.println("Press ENTER...");
                    sc.nextLine();

                    System.out.println("""
                            "Anyway...
                            
                            Be careful.
                            
                            Some truths are better left hidden."
                            """);

                    System.out.println("Press ENTER...");
                    sc.nextLine();

                    System.out.println("""
                            The strange man disappears.
                            
                            What will you do?
                            
                            continue
                            go back
                            """);

                    String forward = sc.nextLine();

                    if (forward.equalsIgnoreCase("continue")) {

                        System.out.println("""
                                The path is blocked.
                                
                                You are forced to return.
                                """);

                    } else {

                        System.out.println("""
                                You decide to return to the crossroads.
                                """);

                    }

                    break;

                default:

                    System.out.println("Invalid choice.");

            }

        } while (pathChoice != 1);

// ======================================
// MERCHANT SHOP
// ======================================

        int swordPrice = 120;
        int shieldPrice = 100;
        int macePrice = 80;
        int spearPrice = 150;

        System.out.println("""
                ==========================================
                          MERCHANT'S SHOP
                ==========================================
                """);

        System.out.println("Press ENTER...");
        sc.nextLine();

        System.out.println("""
                Merchant:
                
                Welcome, traveler.
                
                Take a look at my collection.
                """);

        System.out.println("""
                ===============================
                1 - Gold Sword (+8 ATK) 120G
                2 - Shield (+6 DEF) 100G
                3 - Mace (+5 ATK +1 DEF) 80G
                4 - Spear (+12 ATK) 150G
                5 - Leave Shop
                ===============================
                """);

        int shopChoice = sc.nextInt();
        sc.nextLine();

        switch (shopChoice) {

            case 1:

                if (gold >= swordPrice) {

                    gold -= swordPrice;
                    attack += 8;

                    characterWeapon = "Gold Sword";

                    inventory[inventoryCount] = "Gold Sword";
                    inventoryCount++;

                    System.out.println("You purchased the Gold Sword!");

                } else {

                    System.out.println("Not enough gold.");

                }

                break;

            case 2:

                if (gold >= shieldPrice) {

                    gold -= shieldPrice;
                    defense += 6;

                    inventory[inventoryCount] = "Shield";
                    inventoryCount++;

                    System.out.println("You purchased the Shield!");

                } else {

                    System.out.println("Not enough gold.");

                }

                break;

            case 3:

                if (gold >= macePrice) {

                    gold -= macePrice;

                    attack += 5;
                    defense += 1;

                    characterWeapon = "Mace";

                    inventory[inventoryCount] = "Mace";
                    inventoryCount++;

                    System.out.println("You purchased the Mace!");

                } else {

                    System.out.println("Not enough gold.");

                }

                break;

            case 4:

                if (gold >= spearPrice) {

                    gold -= spearPrice;

                    attack += 12;

                    characterWeapon = "Spear";

                    inventory[inventoryCount] = "Spear";
                    inventoryCount++;

                    System.out.println("You purchased the Spear!");

                } else {

                    System.out.println("Not enough gold.");

                }

                break;

            case 5:

                System.out.println("You leave the shop.");
                break;

            default:

                System.out.println("Invalid choice.");

        }

        System.out.println("\nCurrent Gold : " + gold);
        System.out.println("Current Weapon : " + characterWeapon);
        System.out.println("Press ENTER...");
        sc.nextLine();

        // ======================================
// FINAL MENU
// ======================================

        boolean gameRunning = true;

        while (gameRunning) {

            System.out.println("""
                    ==========================================
                                 GAME MENU
                    ==========================================
                    
                    1 - Player
                    2 - Inventory
                    3 - Continue Adventure
                    4 - Exit Game
                    """);

            System.out.print("> ");

            int finalMenu = sc.nextInt();
            sc.nextLine();

            switch (finalMenu) {

                case 1:

                    System.out.println("""
                            ================ PLAYER ================
                            """);

                    System.out.println("Name      : " + characterName);
                    System.out.println("Age       : " + characterAge);
                    System.out.println("Height    : " + characterHeight + " m");
                    System.out.println("Weapon    : " + characterWeapon);

                    System.out.println();

                    System.out.println("Level     : " + level);
                    System.out.println("Health    : " + health);
                    System.out.println("Attack    : " + attack);
                    System.out.println("Defense   : " + defense);
                    System.out.println("Gold      : " + gold);

                    System.out.println("\nPress ENTER...");
                    sc.nextLine();

                    break;

                case 2:

                    System.out.println("""
                            =============== INVENTORY ===============
                            """);

                    if (inventoryCount == 0) {

                        System.out.println("Inventory is empty.");

                    } else {

                        for (int i = 0; i < inventoryCount; i++) {

                            System.out.println((i + 1) + ". " + inventory[i]);

                        }

                    }

                    System.out.println("\nPress ENTER...");
                    sc.nextLine();

                    break;

                case 3:

                    System.out.println("""
                            ==========================================
                            The story will continue...
                            
                            Version 0.5
                            Coming Soon...
                            ==========================================
                            """);

                    System.out.println("Press ENTER...");
                    sc.nextLine();

                    break;

                case 4:

                    gameRunning = false;
                    break;

                default:

                    System.out.println("Invalid choice.");

            }

        }
        sc.close();

        System.out.println("""
                ==========================================
                      END OF VERSION 0.4
                ==========================================
                
                Thank you for playing
                Legends of Eldoria!
                
                See you in Version 0.5!
                
                ==========================================
                """);
    }
}