import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Your Name: ");
        String name = scanner.nextLine();
        GameCharacter human = new Player(name, 50);

        human.setEquiped("Sword", 20);
        human.setInventory(human.getEquiped());


        while (true) {

            GameCharacter enemy = Npc.spawnNpc();
            System.out.printf("A scary-looking %s runs towards you. It has a %s in hand\n", enemy.getName(), enemy.getEquiped().getName());
            while (human.getHitPoints() > 0 && enemy.getHitPoints() > 0) {
                System.out.println("Attack (Enter) or flee (q)?\n");
                String choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("q")) {
                    System.out.println("You decide to make a run for it.");
                    break;
                }
                System.out.printf("%s hits %s with a %s for %d HP. \n%s has %d HP left.\n", human.getName(), enemy.getName(),human.getEquiped().getName(), human.attack(enemy), enemy.getName(), Math.max(0, enemy.getHitPoints()));
                if (enemy.getHitPoints() <= 0) {
                    System.out.printf("%s is dead. %s wins with %d HP left\n", enemy.getName(), human.getName(), human.getHitPoints());
                    if (Tools.getRandNum(1,100) <= 50){
                        int healed = Tools.getRandNum(1,25);
                        human.heal(healed);
                        System.out.printf("You found a healing potion and healed %s HP\n", healed);
                        if (human.getHitPoints() >= 50) {
                            human.setHitPoints(50);
                        }
                    }
                        System.out.printf("You have now %s HP left\n", human.getHitPoints());
                    break;
                }
                System.out.printf("%s hits %s with a %s for %d HP. \n%s has %d HP left.\n", enemy.getName(), human.getName(),enemy.getEquiped().getName(), enemy.attack(human), human.getName(), Math.max(0, human.getHitPoints()));
                if (human.getHitPoints() <= 0) {

                    System.out.printf("%s is dead. %s wins with %d HP left\n", human.getName(), enemy.getName(), enemy.getHitPoints());
                    break;
                }

            }
            if (human.getHitPoints() <= 0) {
                System.out.println("Game Over." + "Thanks for playing!");
                break;
            }
            System.out.println("Play again (Enter), Quit (q), Inventory (i)?\n");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("q")) {
                System.out.println("Quit Game." + "Thanks for playing!");
                break;
            }
            if (choice.equalsIgnoreCase("i")) {
                System.out.println(human.showInventory());
            }
        }
    }
}
