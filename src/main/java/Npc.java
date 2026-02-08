import java.util.Random;

public class Npc extends GameCharacter {

    public Npc(String name) {
        super(name, (new Random().nextInt(31) + 20));
        this.dexterity = 0.5;
        String[] weaponames = {"Sword", "Staff", "Dagger", "Mace"};
        super.setEquiped(weaponames[new Random().nextInt(4)], (new Random().nextInt(30) + 10));
    }

    static GameCharacter spawnNpc() {
        String[] names = {"Goblin", "Witch", "Ghoul", "Skeleton"};
        return new Npc(names[(new Random().nextInt(4))]);
    }
}
