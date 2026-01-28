import java.util.Random;

public class Npc extends GameCharacter {

    public Npc(String name) {
        super(name, (new Random().nextInt(31) + 20));
        this.dexterity = 0.5;
        super.setEquiped("punch", (new Random().nextInt(30) + 10));
    }
}
