public class Npc extends GameCharacter {
    public Npc(String name) {
        super(name, (int) (Math.random() * (60) + 1));
        this.dexterity = 0.5;
        super.setEquiped("punch", (int) (Math.random() * (60 - 20) + 1));
    }
}
