import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Your Name: ");
        String name = scanner.nextLine();
        GameCharacter human = new Player(name, 50);
        human.setEquiped("Sword", 20);

        while (true) {

            GameCharacter enemy = new Npc("Ghoul");
            System.out.printf("A scary-looking %s runs towards you.\n", enemy.getName());
            while (human.getHitPoints() > 0 && enemy.getHitPoints() > 0) {
                System.out.println("Attack (Enter) or flee (q)?\n");
                String choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("q")) {
                    System.out.println("You decide to make a run for it.");
                    break;
                }
                System.out.printf("%s hits %s for %d HP. \n%s has %d HP left.\n", human.getName(), enemy.getName(), human.attack(enemy), enemy.getName(), Math.max(0, enemy.getHitPoints()));
                if (enemy.getHitPoints() <= 0) {
                    System.out.printf("%s is dead. %s wins with %d health left\n", enemy.getName(), human.getName(), human.getHitPoints());
                    break;
                }
                System.out.printf("%s hits %s for %d HP. \n%s has %d HP left.\n", enemy.getName(), human.getName(), enemy.attack(human), human.getName(), Math.max(0, human.getHitPoints()));
                if (human.getHitPoints() <= 0) {

                    System.out.printf("%s is dead. %s wins with %d health left\n", human.getName(), enemy.getName(), enemy.getHitPoints());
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
