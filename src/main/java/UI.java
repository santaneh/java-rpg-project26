import java.util.Scanner;

public class UI {

    public static Scanner scanner = new Scanner(System.in);
    public static String choice;

    public static void message(String msg) {
        System.out.println(msg);
    }

    public static void message(String msg, Object... arg) {
        System.out.printf(msg, arg);
    }

    public static void chooseName(GameCharacter player) {
        UI.message("Your Name:");
        String name = scanner.nextLine();
        player.setName(name);
        player.setInventory(new Weapon("Fist", 10));
        player.setInventory(new Weapon("Sword", 25));
    }

    public static boolean saveFound(GameCharacter saved) {
        UI.message("Old save found do you want to load it? Yes(Y) or No(N)");
        choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("y")) {
            UI.message("Save file loaded your character name is %s\n", saved.getName());
            UI.message("%s has these items \n%s", saved.getName(), saved.showInventory());
            return true;
        } else {
            UI.message("Save file not loaded starting game");
            return false;
        }
    }

    public static GameCharacter spawnEnemy() {
        GameCharacter enemy = Npc.spawnNpc();
        System.out.printf("A scary-looking %s runs towards you. It has a %s in hand\n", enemy.getName(), enemy.getEquiped().getName());
        return enemy;
    }

    public static Boolean makeAttack() {
        System.out.println("Attack (Enter) or flee (Q)?\n");
        choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("q")) {
            System.out.println("You decide to make a run for it.\n");
            return false;
        }
        return true;
    }

    public static void choseWeapon(GameCharacter human) {
        while (true) {
            System.out.println("Which weapon do you want to use\n");
            System.out.println(human.showInventory());
            choice = scanner.nextLine();
            try {
                Weapon chosen = human.getInventory(Integer.parseInt(choice) - 1);
                System.out.printf("You chose %s \n", chosen.getName());
                human.setEquiped(chosen);
                return;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number! \n");
            } catch (Exception e) {
                System.out.println("Invalid input try again! \n");
            }
        }
    }

    public static boolean showAttack(GameCharacter human, GameCharacter enemy) {

        System.out.printf("%s hits %s with a %s for %d HP. \n%s has %d HP left.\n", human.getName(), enemy.getName(), human.getEquiped().getName(), human.attack(enemy), enemy.getName(), Math.max(0, enemy.getHitPoints()));
        if (enemy.getHitPoints() <= 0) {
            System.out.printf("%s is dead. %s wins with %d HP left\n", enemy.getName(), human.getName(), human.getHitPoints());
            System.out.printf("%s dropped a  %s with %d damage. Do you want to pick it up? yes(Y) or no(N)\n", enemy.getName(), enemy.getEquiped().getName(), enemy.getEquiped().getDamage());
            choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("y")) {
                human.setInventory(enemy.getEquiped());
                System.out.println("You picked up the weapon");
            } else System.out.println("You did not pick up the weapon");
            if (Tools.getRandNum(1, 100) <= 50) {
                int healed = Tools.getRandNum(1, 25);
                human.heal(healed);
                System.out.printf("You found a healing potion and healed %s HP\n", healed);
                if (human.getHitPoints() >= 50) {
                    human.setHitPoints(50);
                }
            }
            System.out.printf("You have now %s HP left\n", human.getHitPoints());
            return true;
        }
        System.out.printf("%s hits %s with a %s for %d HP. \n%s has %d HP left.\n", enemy.getName(), human.getName(), enemy.getEquiped().getName(), enemy.attack(human), human.getName(), Math.max(0, human.getHitPoints()));
        if (human.getHitPoints() <= 0) {

            System.out.printf("%s is dead. %s wins with %d HP left\n", human.getName(), enemy.getName(), enemy.getHitPoints());
            return false;
        }
        return true;
    }

    public static String chooseGameLoop(GameCharacter human, Object saved) {
        System.out.println("Play again (Enter), Quit (Q), Inventory (I)?\n");
        choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("q")) {
            while (true) {
                System.out.println("Do you want to save the game before quitting Yes(Y) or No(N)?");
                choice = scanner.nextLine();
                if (choice.equalsIgnoreCase("y")) {
                    try {
                        if (saved != null) {
                            System.out.println("Overwriting old save file");
                        }
                        Tools.saveGame(human, "./save/save.sav");
                        System.out.println("Quitting and Saving game \n Saved Game!");
                        break;
                    } catch (Exception e) {
                        System.out.println("Error while saving try again!");
                    }
                } else {
                    System.out.println("Quitting game without saving");
                    break;
                }
            }
            System.out.println("Quit Game." + "Thanks for playing!");
            return "q";
        }
        if (choice.equalsIgnoreCase("i")) {
            while (true) {
                System.out.println("Do you want to throw away an item? Yes(Y) or No(N)");
                choice = scanner.nextLine();
                if (choice.equalsIgnoreCase("y")) {
                    System.out.println("Which weapon do you want to remove?");
                    System.out.println(human.showInventory());
                    choice = scanner.nextLine();
                    try {
                        if (Integer.parseInt(choice) == 1) {
                            System.out.printf("You can't throw away your %s\n", human.getInventory(Integer.parseInt(choice) - 1).getName());
                            continue;
                        }
                        System.out.printf("You threw away your %s \n", human.deleteItem(Integer.parseInt(choice) - 1));
                        System.out.printf("Your have these items in your inventory \n%s", human.showInventory());
                        return "c";
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a number! \n");
                    } catch (Exception e) {
                        System.out.println("Invalid input try again! \n");
                    }
                } else {
                    System.out.println("You chose not to throw away a weapon");
                    return "c";
                }
            }
        }
        return "break";
    }

}
