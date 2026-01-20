public class Main {
    public static void main(String[] args) {

        GameCharacter human = new GameCharacter("Human",120);
        GameCharacter ghoul = new GameCharacter("Ghoul,",40);

        int humanHP = human.getHitPoints();
        int ghoulHP = ghoul.getHitPoints();

        System.out.println("A scary-looking Ghoul runs towards you. You decide to attack.");
        while (humanHP >= 0 && ghoulHP >= 0) {
            ghoul.takeDamage(20);
            ghoulHP = ghoul.getHitPoints();
            if (ghoulHP <= 0){
                System.out.printf("Player hits Ghoul for %d HP. Ghoul has %d HP left.\n",20, 0);
                System.out.println("Ghoul is dead");
                System.out.println("Human wins");
                break;
            }
            System.out.printf("Player hits Ghoul for %d HP. Ghoul has %d HP left.\n",20, ghoulHP);
            human.takeDamage(20);
            humanHP = human.getHitPoints();
            if (humanHP <= 0) {
                System.out.printf("Ghoul hits Player for %d HP. Player has %d HP left.\n",20, 0);
                System.out.println("Human is dead");
                System.out.println("Ghoul wins");
                break;
            }
            System.out.printf("Ghoul hits Player for %d HP. Player has %d HP left.\n",20, humanHP);
        }
    }
}
