public class Main {
    public static void main(String[] args) {

        GameCharacter human = new Player("Human", 20);
        GameCharacter ghoul = new Npc("Ghoul,", 20);

        human.setEquiped("Gun",50);

        int humanHP = human.getHitPoints();
        int ghoulHP = ghoul.getHitPoints();
        int humanDmg = human.getEquiped().getDamage();
        int ghoulDmg = ghoul.getEquiped().getDamage();

        System.out.println("A scary-looking Ghoul runs towards you. You decide to attack.");
        while (human.getHitPoints() > 0 && ghoul.getHitPoints() > 0) {
            System.out.printf("Player hits Ghoul for %d HP. Ghoul has %d HP left.\n", human.attack(ghoul), Math.max(0,ghoul.getHitPoints()));
            if (ghoul.getHitPoints() <= 0) {
                System.out.println("Ghoul is dead");
                System.out.println("Human wins");
                break;
            }
            System.out.printf("Ghoul hits Player for %d HP. Player has %d HP left.\n", ghoul.attack(human), Math.max(0,human.getHitPoints()));
            if (human.getHitPoints() <= 0) {

                System.out.println("Human is dead");
                System.out.println("Ghoul wins");
                break;
            }
        }
    }
}
