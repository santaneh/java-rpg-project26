import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Your Name: ");
        String name = scanner.nextLine();
        GameCharacter human = new Player(name, 50);
        human.setEquiped("Sword", 20);

        /*int humanHP = human.getHitPoints();
        int ghoulHP = ghoul.getHitPoints();
        int humanDmg = human.getEquiped().getDamage();
        int ghoulDmg = ghoul.getEquiped().getDamage();*/

        while (true) {

            System.out.println("A scary-looking Ghoul runs towards you.\n");
            GameCharacter ghoul = new Npc("Ghoul");
            while (human.getHitPoints() > 0 && ghoul.getHitPoints() > 0) {
                System.out.println("Attack (Enter) or flee (q)?\n");
                String choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("q")) {
                    System.out.println("You decide to make a run for it.");
                    break;
                }
                System.out.printf("Player hits Ghoul for %d HP. \nGhoul has %d HP left.\n", human.attack(ghoul), Math.max(0, ghoul.getHitPoints()));
                if (ghoul.getHitPoints() <= 0) {
                    System.out.printf("Ghoul is dead. %s wins with %d health left\n", human.getName(), human.getHitPoints());
                    break;
                }
                System.out.printf("Ghoul hits Player for %d HP. \nPlayer has %d HP left.\n", ghoul.attack(human), Math.max(0, human.getHitPoints()));
                if (human.getHitPoints() <= 0) {

                    System.out.printf("Human is dead. %s wins with %d health left\n", ghoul.getName(), ghoul.getHitPoints());
                    break;
                }

            }
            if (human.getHitPoints() <= 0) {
                System.out.println("Game Over." + "Thanks for playing!");
                break;
            }
            System.out.println("Play again (Enter), or quit (q)?\n");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("q")) {
                System.out.println("Quit Game." + "Thanks for playing!");
                break;
            }
        }
    }
}
